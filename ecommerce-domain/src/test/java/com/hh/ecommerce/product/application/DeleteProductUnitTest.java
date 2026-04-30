package com.hh.ecommerce.product.application;

import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.port.input.IDeleteProduct;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Tests unitaires liés au cas d'utilisation spécifié par l'interface {@link IDeleteProduct}
 */
@ExtendWith(MockitoExtension.class)
public class DeleteProductUnitTest {

    @Mock
    private IProductRepositoryPort productRepository;

    private IDeleteProduct deleteProductService;

    @BeforeEach
    void setUp() {
        this.deleteProductService = new ProductService(productRepository);
    }
    
    @DisplayName("Quand on supprime un produit, alors le produit est supprimé du catalogue.")
    @Test
    void shouldDeleteProduct() {

        // GIVEN
        var uuidProductToRemove = UUID.randomUUID();
        
     // stub
        Mockito.when(productRepository.existsByInternalReference(uuidProductToRemove)).thenReturn(true);

        // WHEN
        deleteProductService.delete(uuidProductToRemove);

        // THEN
        Mockito.verify(productRepository).deleteByInternalReference(uuidProductToRemove);
    }
    
    @DisplayName("Quand on supprime un produit qui n'existe pas dans le catalogue, alors le service échoue avec une ProductNotFoundException.")
    @Test
    void shouldThrowProductNotFoundException() {

        // GIVEN
        var uuidProductToRemove = UUID.randomUUID();
        
        // stub
        Mockito.when(productRepository.existsByInternalReference(uuidProductToRemove)).thenReturn(false);

        // WHEN THEN
        Assertions.assertThrows(ProductNotFoundException.class,() -> deleteProductService.delete(uuidProductToRemove));

        // THEN
        Mockito.verify(productRepository, Mockito.never()).deleteByInternalReference(uuidProductToRemove);
    }
}
