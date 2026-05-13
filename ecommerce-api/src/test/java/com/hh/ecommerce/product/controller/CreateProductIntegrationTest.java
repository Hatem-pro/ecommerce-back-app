package com.hh.ecommerce.product.controller;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.stream.Stream;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.hh.ecommerce.common.exception.BusinessException;
import com.hh.ecommerce.product.adapter.ProductWebAdapter;
import com.hh.ecommerce.product.exception.ProductCodeAlreadyExistsException;
import com.hh.ecommerce.product.exception.ProductNameAlreadyExistsException;
import com.hh.ecommerce.product.mapper.CreateProductRequestMapperImpl;
import com.hh.ecommerce.product.mapper.ProductDtoMapperImpl;
import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.input.ICreateProduct;
import com.hh.ecommerce.product.port.input.IDeleteProduct;
import com.hh.ecommerce.product.port.input.IGetProducts;
import com.hh.ecommerce.product.port.input.IUpdateStockProduct;

@WebMvcTest(ProductController.class)
@Import({ProductWebAdapter.class, CreateProductRequestMapperImpl.class, ProductDtoMapperImpl.class})
class CreateProductIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private ICreateProduct createProductPort;
    
    @MockBean
    private IGetProducts getProducts; 
    
    @MockBean
    private IUpdateStockProduct updateStockProduct;
    
    @MockBean
    private IDeleteProduct deleteProduct;
    
    @DisplayName("Quand on crée un produit, alors la sauvegarde du produit est lancée et le code 201 est renvoyé.")
    @Test
    void shouldReturn201() throws Exception {
        
        // GIVEN
        var json = """
                {
                    "name": "nomProduit",
                    "category": "categorieProduit",
                    "description": "Desciption produit",
                    "price": 50,
                    "code": "codeProduit",
                    "quantity": 20,
                    "image": "imageProduit"
                }
                """;
        
        var savedProduct = Product.builder()
                .category("categorieProduit")
                .code("codeProduit")
                .description("Desciption produit")
                .image("imageProduit")
                .internalReference(UUID.randomUUID())
                .name("nomProduit")
                .price(BigDecimal.valueOf(50))
                .quantity(20)
                .version(0L)
                .build();
        
        // stub
        Mockito.when(createProductPort.createProduct(ArgumentMatchers.any())).thenReturn(savedProduct);

        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers
                        .header()
                        .string("Location", Matchers.containsString("/api/products/%s".formatted(savedProduct.getInternalReference().toString()))));

        // On vérifie que l'API a bien appelé le domaine
        Mockito.verify(createProductPort).createProduct(ArgumentMatchers.any());
    }
    
    @DisplayName("Quand on tente de créer un produit avec un champs devant avoir une valeur unique et déjà existante, "
            + "alors la sauvegarde du produit échoue et le code 409 est renvoyé.")
    @ParameterizedTest
    @MethodSource("provideExceptionsFor409")
    void shouldReturn409(BusinessException exception) throws Exception {
        
        // GIVEN
        var json = """
                {
                    "name": "nomProduit",
                    "category": "categorieProduit",
                    "description": "Desciption produit",
                    "price": 50,
                    "code": "codeProduit",
                    "quantity": 20,
                    "image": "imageProduit"
                }
                """;
        
        // stub
        Mockito.when(createProductPort.createProduct(ArgumentMatchers.any())).thenThrow(exception);

        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isConflict());
    }
    
    private static Stream<BusinessException> provideExceptionsFor409() {
        return Stream.of(
                new ProductCodeAlreadyExistsException("codeProduit"),
                new ProductNameAlreadyExistsException("nomProduit"));
    }
    
    @DisplayName("Quand on tente de créer un produit avec des données en entrée invalides, alors le code 400 est renvoyé directement.")
    @ParameterizedTest
    @MethodSource("provideExceptionsFor400")
    void shouldReturn400(String json) throws Exception {
        
        // GIVEN

        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
        
        Mockito.verify(createProductPort, Mockito.never()).createProduct(ArgumentMatchers.any());
    }
    
    private static Stream<String> provideExceptionsFor400() {
        return Stream.of(
                """
                {
                    "name": "",
                    "category": "categorieProduit",
                    "description": "Desciption produit",
                    "price": 50,
                    "code": "codeProduit",
                    "quantity": 20,
                    "image": "imageProduit"
                }
                """,
                """
                {
                    "name": "nomProduit",
                    "category": "",
                    "description": "Desciption produit",
                    "price": 50,
                    "code": "codeProduit",
                    "quantity": 20,
                    "image": "imageProduit"
                }
                """,
                """
                {
                    "name": "nomProduit",
                    "category": "categorieProduit",
                    "description": "",
                    "price": 50,
                    "code": "codeProduit",
                    "quantity": 20,
                    "image": "imageProduit"
                }
                """,
                """
                {
                    "name": "nomProduit",
                    "category": "categorieProduit",
                    "description": "Desciption produit",
                    "price": -50,
                    "code": "codeProduit",
                    "quantity": 20,
                    "image": "imageProduit"
                }
                """,
                """
                {
                    "name": "nomProduit",
                    "category": "categorieProduit",
                    "description": "Desciption produit",
                    "price": 50,
                    "code": "",
                    "quantity": 20,
                    "image": "imageProduit"
                }
                """,
                """
                {
                    "name": "nomProduit",
                    "category": "categorieProduit",
                    "description": "Desciption produit",
                    "price": 50,
                    "code": "codeProduit",
                    "quantity": -20,
                    "image": "imageProduit"
                }
                """,
                """
                {
                    "name": "nomProduit",
                    "category": "categorieProduit",
                    "description": "Desciption produit",
                    "price": 50,
                    "code": "codeProduit",
                    "quantity": 20,
                    "image": ""
                }
                """);
    }
}
