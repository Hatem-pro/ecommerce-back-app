package com.hh.ecommerce.product.controller;

import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.adapter.ProductWebAdapter;
import com.hh.ecommerce.product.mapper.CreateProductRequestMapperImpl;
import com.hh.ecommerce.product.mapper.ProductDtoMapperImpl;
import com.hh.ecommerce.product.port.input.ICreateProduct;
import com.hh.ecommerce.product.port.input.IDeleteProduct;
import com.hh.ecommerce.product.port.input.IGetProducts;
import com.hh.ecommerce.product.port.input.IUpdateStockProduct;

@WebMvcTest(ProductController.class)
@Import({ProductWebAdapter.class, CreateProductRequestMapperImpl.class, ProductDtoMapperImpl.class})
class DeleteProductIntegrationTest {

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
    
    @DisplayName("Quand on demande à supprimer un produit, alors le produit doit être supprimé et le code http 204 est retourné.")
    @Test
    void shouldDeleteProductAndReturn204() throws Exception {
        
        
        // GIVEN
        var internalReference = UUID.randomUUID();

        // WHEN & THEN
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/products/{uuid}", internalReference))
                .andExpect(MockMvcResultMatchers.status().isNoContent());

        Mockito.verify(deleteProduct).delete(internalReference);
    }
    
    @DisplayName("Quand on tente de supprimer un produit qui n'est pas dans le cataloguer, alors la suppression échoue et le code 404 est renvoyé.")
    @Test
    void shouldReturn404() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        
        // stub
        Mockito.doThrow(new ProductNotFoundException(internalReference)).when(deleteProduct).delete(internalReference);

        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/products/{uuid}", internalReference))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
        
        Mockito.verify(deleteProduct).delete(internalReference);
    }
}
