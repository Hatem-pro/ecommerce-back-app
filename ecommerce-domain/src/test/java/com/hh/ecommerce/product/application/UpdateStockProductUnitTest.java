package com.hh.ecommerce.product.application;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.common.exception.InvalidArgumentQuantityException;
import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.exception.InvalidProductQuantityException;
import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.input.IUpdateStockProduct;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Tests unitaires liés au cas d'utilisation spécifié par l'interface {@link IUpdateStockProduct}
 */
@ExtendWith(MockitoExtension.class)
class UpdateStockProductUnitTest {

    @Mock
    private IProductRepositoryPort productRepository;
    
    private IUpdateStockProduct updateStockProduct;
    
    @BeforeEach
    void setUp() {
        this.updateStockProduct = new ProductService(productRepository);
    }
    
    @DisplayName("Quand on ajoute du stock à un produit, alors la mise à jour du produit est lancée avec le stock augmenté de la quantité et la version incrémentée.")
    @Test
    void shouldUpdateQuantityWhenIncrease() {
        
        // GIVEN
        var initialQuantity = 10;
        var initialVersion = 3;
        var concernedProduct = Product.builder()
                .category("categorie1")
                .code("code")
                .description("Description du produit")
                .image("imageProduit")
                .name("nomProduit")
                .price(BigDecimal.TEN)
                .quantity(initialQuantity)
                .version(initialVersion)
                .internalReference(UUID.randomUUID())
                .build();
        
        var quantityToAdd = 5;
        
        // stub
        Mockito.when(productRepository.findByInternalReference(concernedProduct.getInternalReference())).thenReturn(Optional.of(concernedProduct));
        
        // WHEN
        updateStockProduct.increaseStock(concernedProduct.getInternalReference(), quantityToAdd);
        
        // THEN
        Mockito.verify(productRepository).save(concernedProduct);
        
        // Verification des données générées
        Assertions.assertEquals(initialQuantity + quantityToAdd, concernedProduct.getQuantity());
        Assertions.assertEquals(initialVersion + 1, concernedProduct.getVersion());
    }
    
    @DisplayName("Quand on tente d'ajouter du stock avec une quantité négative, alors le service échoue et renvoie une InvalidStockAdjustmentException.")
    @Test
    void shouldthrowsInvalidStockAdjustmentExceptionWhenIncrease() {
        
        // GIVEN
        var initialQuantity = 10;
        var initialVersion = 3;
        var concernedProduct = Product.builder()
                .category("categorie1")
                .code("code")
                .description("Description du produit")
                .image("imageProduit")
                .name("nomProduit")
                .price(BigDecimal.TEN)
                .quantity(initialQuantity)
                .version(initialVersion)
                .internalReference(UUID.randomUUID())
                .build();
        
        var quantityToAdd = -5;
        
        // stub
        Mockito.when(productRepository.findByInternalReference(concernedProduct.getInternalReference())).thenReturn(Optional.of(concernedProduct));
        
        // WHEN THEN
        Assertions.assertThrows(InvalidArgumentQuantityException.class,() -> updateStockProduct.increaseStock(concernedProduct.getInternalReference(), quantityToAdd));
    }
    
    @DisplayName("Quand on tente d'ajouter du stock à un produit non existant, alors le service échoue et renvoie une ProductNotFoundException.")
    @Test
    void shouldthrowsProductNotFoundExceptionWhenIncrease() {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantityToAdd = 5;
        
        // stub
        Mockito.when(productRepository.findByInternalReference(internalReference)).thenReturn(Optional.empty());
        
        // WHEN THEN
        Assertions.assertThrows(ProductNotFoundException.class,() -> updateStockProduct.increaseStock(internalReference, quantityToAdd));
    }
    
    @DisplayName("Quand on retire du stock à un produit, alors la mise à jour du produit est lancée avec le stock diminué de la quantité et la version incrémentée.")
    @Test
    void shouldUpdateQuantityWhenDecrease() {
        
        // GIVEN
        var initialQuantity = 10;
        var initialVersion = 3;
        var concernedProduct = Product.builder()
                .category("categorie1")
                .code("code")
                .description("Description du produit")
                .image("imageProduit")
                .name("nomProduit")
                .price(BigDecimal.TEN)
                .quantity(initialQuantity)
                .version(initialVersion)
                .internalReference(UUID.randomUUID())
                .build();
        
        var quantityToRemove = 5;
        
        // stub
        Mockito.when(productRepository.findByInternalReference(concernedProduct.getInternalReference())).thenReturn(Optional.of(concernedProduct));
        
        // WHEN
        updateStockProduct.decreaseStock(concernedProduct.getInternalReference(), quantityToRemove);
        
        // THEN
        Mockito.verify(productRepository).save(concernedProduct);
        
        // Verification des données générées
        Assertions.assertEquals(initialQuantity - quantityToRemove, concernedProduct.getQuantity());
        Assertions.assertEquals(initialVersion + 1, concernedProduct.getVersion());
    }
    
    @DisplayName("Quand on tente de retirer du stock avec une quantité négative, alors le service échoue et renvoie une InvalidStockAdjustmentException.")
    @Test
    void shouldthrowsInvalidStockAdjustmentExceptionWhenDecrease() {
        
        // GIVEN
        var initialQuantity = 10;
        var initialVersion = 3;
        var concernedProduct = Product.builder()
                .category("categorie1")
                .code("code")
                .description("Description du produit")
                .image("imageProduit")
                .name("nomProduit")
                .price(BigDecimal.TEN)
                .quantity(initialQuantity)
                .version(initialVersion)
                .internalReference(UUID.randomUUID())
                .build();
        
        var quantityToRemove = -5;
        
        // stub
        Mockito.when(productRepository.findByInternalReference(concernedProduct.getInternalReference())).thenReturn(Optional.of(concernedProduct));
        
        // WHEN THEN
        Assertions.assertThrows(InvalidArgumentQuantityException.class,() -> updateStockProduct.decreaseStock(concernedProduct.getInternalReference(), quantityToRemove));
    }
    
    @DisplayName("Quand on tente de retirer une quantité supérieure à la quantité existante, alors le service échoue et renvoie une InvalidProductQuantityException.")
    @Test
    void shouldthrowsInvalidProductQuantityExceptionWhenDecrease() {
        
        // GIVEN
        var initialQuantity = 10;
        var initialVersion = 3;
        var concernedProduct = Product.builder()
                .category("categorie1")
                .code("code")
                .description("Description du produit")
                .image("imageProduit")
                .name("nomProduit")
                .price(BigDecimal.TEN)
                .quantity(initialQuantity)
                .version(initialVersion)
                .internalReference(UUID.randomUUID())
                .build();
        
        var quantityToRemove = 15;
        
        // stub
        Mockito.when(productRepository.findByInternalReference(concernedProduct.getInternalReference())).thenReturn(Optional.of(concernedProduct));
        
        // WHEN THEN
        Assertions.assertThrows(InvalidProductQuantityException.class,() -> updateStockProduct.decreaseStock(concernedProduct.getInternalReference(), quantityToRemove));
    }
    
    @DisplayName("Quand on tente de retirer du stock à un produit non existant, alors le service échoue et renvoie une ProductNotFoundException.")
    @Test
    void shouldthrowsProductNotFoundExceptionWhenDecrease() {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantityToRemove = 5;
        
        // stub
        Mockito.when(productRepository.findByInternalReference(internalReference)).thenReturn(Optional.empty());
        
        // WHEN THEN
        Assertions.assertThrows(ProductNotFoundException.class,() -> updateStockProduct.decreaseStock(internalReference, quantityToRemove));
    }
}
