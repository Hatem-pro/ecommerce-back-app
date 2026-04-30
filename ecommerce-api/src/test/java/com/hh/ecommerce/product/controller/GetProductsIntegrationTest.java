package com.hh.ecommerce.product.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.hh.ecommerce.product.adapter.ProductWebAdapter;
import com.hh.ecommerce.product.mapper.CreateProductRequestMapperImpl;
import com.hh.ecommerce.product.mapper.ProductDtoMapperImpl;
import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.input.ICreateProduct;
import com.hh.ecommerce.product.port.input.IDeleteProduct;
import com.hh.ecommerce.product.port.input.IGetProducts;
import com.hh.ecommerce.product.port.input.IUpdateStockProduct;

@WebMvcTest(ProductController.class)
@Import({ProductWebAdapter.class, CreateProductRequestMapperImpl.class, ProductDtoMapperImpl.class})
class GetProductsIntegrationTest {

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
    
    @DisplayName("Quand on demande le catalogue, alors le catalogue est renvoyé avec un code http 200.")
    @Test
    void shouldReturn200() throws Exception {
        
        // GIVEN
        var catalog = Stream.of(
                Product.builder()
                        .category("categorie")
                        .code("code1")
                        .description("Description du produit1")
                        .image("imageProduit1")
                        .name("nomProduit1")
                        .price(BigDecimal.TEN)
                        .quantity(5)
                        .version(3)
                        .internalReference(UUID.randomUUID())
                        .build(),
                Product.builder()
                        .category("categorie")
                        .code("code2")
                        .description("Description du produit2")
                        .image("imageProduit2")
                        .name("nomProduit2")
                        .price(BigDecimal.TEN)
                        .quantity(15)
                        .version(13)
                        .internalReference(UUID.randomUUID())
                        .build())
                .collect(Collectors.toCollection(ArrayList::new));
        
        // stub
        Mockito.when(getProducts.get()).thenReturn(catalog);

        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.get("/api/products")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$", Matchers.hasSize(2)));
        

        Mockito.verify(getProducts).get();
    }
}
