package com.hh.ecommerce.product.application;

import java.math.BigDecimal;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.product.exception.InvalidProductPriceException;
import com.hh.ecommerce.product.exception.InvalidProductQuantityException;
import com.hh.ecommerce.product.exception.MissingProductDataException;
import com.hh.ecommerce.product.exception.ProductCodeAlreadyExistsException;
import com.hh.ecommerce.product.exception.ProductNameAlreadyExistsException;
import com.hh.ecommerce.product.model.CreateProductCommand;
import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.input.ICreateProduct;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Tests unitaires liés au cas d'utilisation spécifié par l'interface {@link ICreateProduct}
 */
@ExtendWith(MockitoExtension.class)
class CreateProductUnitTest {

    @Mock
    private IProductRepositoryPort productRepository;
    
    /** Cas d'utilisation testé */
    private ICreateProduct createProduct;
    
    @BeforeEach
    void setUp() {
        this.createProduct = new ProductService(productRepository);
    }
    
    @DisplayName("Quand on crée un produit, alors la sauvegarde du produit est lancée avec une référence interne, une version et les données d’entrée renseignées.")
    @Test
    void shouldSaveAndReturnProductWithId() {
        
        // GIVEN
        var productCommand = new CreateProductCommand("produit01", "nomProduit", "description du produit", "imageProduit01", "categorie1", BigDecimal.TEN, 10);
        
        // WHEN
        var productOut = createProduct.createProduct(productCommand);
        
        // THEN
        var productCaptor = ArgumentCaptor.forClass(Product.class);
        Mockito.verify(productRepository).save(productCaptor.capture());
        
        // Verification des données d'entrée
        Assertions.assertEquals(productCommand.category(), productOut.getCategory());
        Assertions.assertEquals(productCommand.code(), productOut.getCode());
        Assertions.assertEquals(productCommand.description(), productOut.getDescription());
        Assertions.assertEquals(productCommand.image(), productOut.getImage());
        Assertions.assertEquals(productCommand.name(), productOut.getName());
        Assertions.assertEquals(productCommand.price(), productOut.getPrice());
        Assertions.assertEquals(productCommand.quantity(), productOut.getQuantity());
        
        // Verification des données générées
        Assertions.assertSame(productCaptor.getValue(), productOut);
        Assertions.assertEquals(productCaptor.getValue().getInternalReference(), productOut.getInternalReference());
        Assertions.assertEquals(productCaptor.getValue().getVersion(), productOut.getVersion());
    }
    
    @DisplayName("Quand on tente de créer un produit avec un 'name' déja existant, alors le service renvoie une ProductNameAlreadyExistsException.")
    @Test
    void shouldThrowsProductNameAlreadyExistsException() {
        
        // GIVEN
        var productCommand = new CreateProductCommand("produit01", "nomProduit", "description du produit", "imageProduit01", "categorie1", BigDecimal.TEN, 10);
        
        // stub
        Mockito.when(productRepository.existsByName(productCommand.name())).thenReturn(true);
        
        // WHEN THEN
        Assertions.assertThrows(ProductNameAlreadyExistsException.class, () -> createProduct.createProduct(productCommand));
    }
    
    @DisplayName("Quand on tente de créer un produit avec un 'code' déja existant, alors le service renvoie une ProductCodeAlreadyExistsException.")
    @Test
    void shouldThrowsProductCodeAlreadyExistsException() {
        
        // GIVEN
        var productCommand = new CreateProductCommand("produit01", "nomProduit", "description du produit", "imageProduit01", "categorie1", BigDecimal.TEN, 10);
        
        // stub
        Mockito.when(productRepository.existsByName(productCommand.name())).thenReturn(false);
        Mockito.when(productRepository.existsByCode(productCommand.code())).thenReturn(true);
        
        // WHEN THEN
        Assertions.assertThrows(ProductCodeAlreadyExistsException.class, () -> createProduct.createProduct(productCommand));
    }
    
    @DisplayName("Quand on tente de créer un produit avec un prix négatif ou nul, alors le service renvoie une InvalidProductPriceException.") 
    @Test
    void shouldThrowsInvalidProductPriceException() {
        
        // GIVEN
        var productCommand = new CreateProductCommand("produit01", "nomProduit", "description du produit", "imageProduit01", "categorie1", BigDecimal.valueOf(-10), 10);
        
        // WHEN THEN
        Assertions.assertThrows(InvalidProductPriceException.class, () -> createProduct.createProduct(productCommand));
    }
    
    @DisplayName("Quand on tente de créer un produit avec une quantité négatif, alors le service renvoie une InvalidProductQuantityException.") 
    @Test
    void shouldThrowsInvalidProductQuantityException() {
        
        // GIVEN
        var productCommand = new CreateProductCommand("produit01", "nomProduit", "description du produit", "imageProduit01", "categorie1", BigDecimal.TEN, -3);
        
        // WHEN THEN
        Assertions.assertThrows(InvalidProductQuantityException.class, () -> createProduct.createProduct(productCommand));
    }
    
    @DisplayName("Quand on tente de créer un produit avec un champs obligatoire absent, alors le service renvoie une MissingProductDataException.") 
    @ParameterizedTest
    @MethodSource("provideInvalidCommands")
    void shouldThrowsMissingProductDataException(CreateProductCommand invalidCommand) {
        
        // WHEN THEN
        Assertions.assertThrows(MissingProductDataException.class, () -> createProduct.createProduct(invalidCommand));
    }
    
    private static Stream<CreateProductCommand> provideInvalidCommands() {
        return Stream.of(
                new CreateProductCommand(null, "nomProduit", "description du produit", "imageProduit01", "categorie1", BigDecimal.TEN, 10),
                new CreateProductCommand("produit01", null, "description du produit", "imageProduit01", "categorie1", BigDecimal.TEN, 10),
                new CreateProductCommand("produit01", "nomProduit", null, "imageProduit01", "categorie1", BigDecimal.TEN, 10),
                new CreateProductCommand("produit01", "nomProduit", "description du produit", null, "categorie1", BigDecimal.TEN, 10),
                new CreateProductCommand("produit01", "nomProduit", "description du produit", "imageProduit01", null, BigDecimal.TEN, 10),
                new CreateProductCommand("produit01", "nomProduit", "description du produit", "imageProduit01", "categorie1", null, 10));
    }
}
