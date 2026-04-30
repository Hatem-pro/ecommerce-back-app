package com.hh.ecommerce.product.controller;

import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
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

import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.adapter.ProductWebAdapter;
import com.hh.ecommerce.product.exception.InvalidProductQuantityException;
import com.hh.ecommerce.product.mapper.CreateProductRequestMapperImpl;
import com.hh.ecommerce.product.mapper.ProductDtoMapperImpl;
import com.hh.ecommerce.product.port.input.ICreateProduct;
import com.hh.ecommerce.product.port.input.IDeleteProduct;
import com.hh.ecommerce.product.port.input.IGetProducts;
import com.hh.ecommerce.product.port.input.IUpdateStockProduct;

@WebMvcTest(ProductController.class)
@Import({ProductWebAdapter.class, CreateProductRequestMapperImpl.class, ProductDtoMapperImpl.class})
class UpdateStockProductIntegrationTest {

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
    
    @DisplayName("Quand on demande à augmenter le stock d'un produit, alors le produit est mis à jour et le code http 204 est retourné.")
    @Test
    void shouldUpdateProductAndReturn204() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = 0;
        var json = "{ \"delta\": 0 }";

        // WHEN & THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/products/{uuid}/increase-stock", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isNoContent());

        Mockito.verify(updateStockProduct).increaseStock(internalReference, quantity);
    }
    
    @DisplayName("Quand on demande à augmenter le stock d'un produit avec une quantité négative, alors la mis à jour échoue et le code http 400 est retourné.")
    @Test
    void shouldReturn400() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var json = "{ \"delta\": -5 }";

        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/products/{uuid}/increase-stock", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());

        Mockito.verify(updateStockProduct, Mockito.never()).increaseStock(ArgumentMatchers.any(), ArgumentMatchers.anyInt());
    }
    
    @DisplayName("Quand on demande à augmenter le stock d'un produit qui n'existe pas dans le catalogue, alors la mis à jour échoue et le code http 404 est retourné.")
    @Test
    void shouldReturn404() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = 5;
        var json = "{ \"delta\": 5 }";

        // stub
        Mockito.doThrow(new ProductNotFoundException(internalReference)).when(updateStockProduct).increaseStock(internalReference, quantity);
        
        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/products/{uuid}/increase-stock", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isNotFound());

        Mockito.verify(updateStockProduct).increaseStock(internalReference, quantity);
    }
    
    @DisplayName("Quand on demande à diminuer le stock d'un produit, alors le produit est mis à jour et le code http 204 est retourné.")
    @Test
    void shouldUpdateProductAndReturn204WhenDecrease() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = 0;
        var json = "{ \"delta\": 0 }";

        // WHEN & THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/products/{uuid}/decrease-stock", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isNoContent());

        Mockito.verify(updateStockProduct).decreaseStock(internalReference, quantity);
    }
    
    @DisplayName("Quand on demande à diminuer le stock d'un produit avec une quantité négative, alors la mis à jour échoue et le code http 400 est retourné.")
    @Test
    void shouldReturn400WhenDecrease() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var json = "{ \"delta\": -5 }";

        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/products/{uuid}/decrease-stock", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());

        Mockito.verify(updateStockProduct, Mockito.never()).decreaseStock(ArgumentMatchers.any(), ArgumentMatchers.anyInt());
    }
    
    @DisplayName("Quand on demande à diminuer le stock d'un produit qui n'existe pas dans le catalogue, alors la mis à jour échoue et le code http 404 est retourné.")
    @Test
    void shouldReturn404WhenDecrease() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = 5;
        var json = "{ \"delta\": 5 }";

        // stub
        Mockito.doThrow(new ProductNotFoundException(internalReference)).when(updateStockProduct).decreaseStock(internalReference, quantity);
        
        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/products/{uuid}/decrease-stock", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isNotFound());

        Mockito.verify(updateStockProduct).decreaseStock(internalReference, quantity);
    }
    
    @DisplayName("Quand on demande à diminuer le stock d'un produit qui se retrouve avec une quantité négative, "
            + "alors la mis à jour échoue et le code http 400 est retourné.")
    @Test
    void shouldReturn400WhenInvalidProductQuantity() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = 5;
        var json = "{ \"delta\": 5 }";

        // stub
        Mockito.doThrow(new InvalidProductQuantityException(-3)).when(updateStockProduct).decreaseStock(internalReference, quantity);
        
        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/products/{uuid}/decrease-stock", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());

        Mockito.verify(updateStockProduct).decreaseStock(internalReference, quantity);
    }
}
