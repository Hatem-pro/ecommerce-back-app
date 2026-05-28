package com.hh.ecommerce.product.service;

import java.math.BigDecimal;
import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.product.exception.ProductCodeAlreadyExistsException;
import com.hh.ecommerce.product.exception.ProductNameAlreadyExistsException;
import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Tests unitaires de {@link ProductChecker}
 */
@ExtendWith(MockitoExtension.class)
class ProductCheckerUnitTest {

    @Mock
    private IProductRepositoryPort productRepository;
    
    /** Classe testé */
    private ProductChecker productChecker;
    
    @BeforeEach
    void setUp() {
        this.productChecker = new ProductChecker(productRepository);
    }
    
    @DisplayName("Si le code et le name fournis ne sont pas déjà existant pour un autre produit, alors rien ne se passe")
    @Test
    void shouldDoNothing() {
        
        // GIVEN
        var product = Product.builder()
                .category("category")
                .code("code")
                .description("description")
                .image("image")
                .internalReference(UUID.randomUUID())
                .name("name")
                .price(BigDecimal.TEN)
                .quantity(10)
                .build();
        
        // stub
        Mockito.when(productRepository.existsByCode(product.getCode())).thenReturn(false);
        Mockito.when(productRepository.existsByName(product.getName())).thenReturn(false);
        
        // WHEN
        productChecker.checkNameAndCode(product);
        
        // THEN
        Mockito.verify(productRepository).existsByCode(product.getCode());
        Mockito.verify(productRepository).existsByName(product.getName());
    }
    
    @DisplayName("Si le name fournie est déjà existant pour un autre produit, alors une ProductNameAlreadyExistsException est levée.")
    @Test
    void shouldThrowsProductNameAlreadyExistsException() {
        
        // GIVEN
        var product = Product.builder()
                .category("category")
                .code("code")
                .description("description")
                .image("image")
                .internalReference(UUID.randomUUID())
                .name("name")
                .price(BigDecimal.TEN)
                .quantity(10)
                .build();
        
        // stub
        Mockito.when(productRepository.existsByName(product.getName())).thenReturn(true);
        
        // WHEN THEN
        Assertions.assertThrows(ProductNameAlreadyExistsException.class, () -> productChecker.checkNameAndCode(product));
    }
    
    @DisplayName("Si le code fournie est déjà existant pour un autre produit, alors une ProductCodeAlreadyExistsException est levée.")
    @Test
    void shouldThrowsProductCodeAlreadyExistsException() {
        
        // GIVEN
        var product = Product.builder()
                .category("category")
                .code("code")
                .description("description")
                .image("image")
                .internalReference(UUID.randomUUID())
                .name("name")
                .price(BigDecimal.TEN)
                .quantity(10)
                .build();
        
        // stub
        Mockito.when(productRepository.existsByName(product.getName())).thenReturn(false);
        Mockito.when(productRepository.existsByCode(product.getCode())).thenReturn(true);
        
        // WHEN THEN
        Assertions.assertThrows(ProductCodeAlreadyExistsException.class, () -> productChecker.checkNameAndCode(product));
    }
}
