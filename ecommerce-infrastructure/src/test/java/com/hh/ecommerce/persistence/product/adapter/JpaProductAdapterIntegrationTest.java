package com.hh.ecommerce.persistence.product.adapter;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.hh.ecommerce.persistence.product.entity.ProductEntity;
import com.hh.ecommerce.persistence.product.mapper.ProductEntityMapperImpl;
import com.hh.ecommerce.persistence.product.repository.JpaProductRepository;
import com.hh.ecommerce.product.model.Product;

@DataJpaTest
@Import({JpaProductAdapter.class, ProductEntityMapperImpl.class})
class JpaProductAdapterIntegrationTest {

    @Autowired
    private JpaProductAdapter jpaProductAdapter;
    
    @Autowired
    private JpaProductRepository jpaProductRepository;

    @DisplayName("Lors de la création d'un produit, le produit est sauvegardé")
    @Test
    void shouldSaveProduct() {
        
        // GIVEN
        Product productToSave = Product.builder()
                .category("categorie")
                .code("code1")
                .description("Description du produit1")
                .image("imageProduit1")
                .name("nomProduit1")
                .price(BigDecimal.TEN)
                .quantity(5)
                .version(0)
                .internalReference(UUID.randomUUID())
                .build();

        // WHEN
        jpaProductAdapter.save(productToSave);

        // THEN
        Optional<ProductEntity> entityInDb = jpaProductRepository.findByInternalReference(productToSave.getInternalReference());
        Assertions.assertTrue(entityInDb.isPresent());
        Assertions.assertEquals(productToSave.getName(), entityInDb.get().getName());
    }
    
    @DisplayName("Lors de la verification de l'existance du produit par nom avec un nom déjà présent pour un autre produit, alors true est retourné.")
    @Test
    void shouldReturnTrueWhenExistsByName() {
        
        // GIVEN
        Product productSaved = Product.builder()
                .category("categorie")
                .code("code1")
                .description("Description du produit1")
                .image("imageProduit1")
                .name("nomProduit1")
                .price(BigDecimal.TEN)
                .quantity(5)
                .version(3)
                .internalReference(UUID.randomUUID())
                .build();

        jpaProductAdapter.save(productSaved);
        
        // WHEN
        var result = jpaProductAdapter.existsByName(productSaved.getName());

        // THEN
        Assertions.assertTrue(result);
    }
    
    @DisplayName("Lors de la verification de l'existance du produit par nom avec un nom absent en bdd, alors false est retourné.")
    @Test
    void shouldReturnFalseWhenExistsByName() {
        
        // GIVEN
        
        // WHEN
        var result = jpaProductAdapter.existsByName("name");

        // THEN
        Assertions.assertFalse(result);
    }
    
    @DisplayName("Lors de la verification de l'existance du produit par code avec un code déjà présent pour un autre produit, alors true est retourné.")
    @Test
    void shouldReturnTrueWhenExistsByCode() {
        
        // GIVEN
        Product productSaved = Product.builder()
                .category("categorie")
                .code("code1")
                .description("Description du produit1")
                .image("imageProduit1")
                .name("nomProduit1")
                .price(BigDecimal.TEN)
                .quantity(5)
                .version(3)
                .internalReference(UUID.randomUUID())
                .build();

        jpaProductAdapter.save(productSaved);
        
        // WHEN
        var result = jpaProductAdapter.existsByCode(productSaved.getCode());

        // THEN
        Assertions.assertTrue(result);
    }
    
    @DisplayName("Lors de la verification de l'existance du produit par code avec un code absent en bdd, alors false est retourné.")
    @Test
    void shouldReturnFalseWhenExistsByCode() {
        
        // GIVEN
        
        // WHEN
        var result = jpaProductAdapter.existsByCode("code");

        // THEN
        Assertions.assertFalse(result);
    }
    
    @DisplayName("Lors de la verification de l'existance du produit par internalReference avec un internalReference déjà présent pour un autre produit, alors true est retourné.")
    @Test
    void shouldReturnTrueWhenExistsByInternalReference() {
        
        // GIVEN
        Product productSaved = Product.builder()
                .category("categorie")
                .code("code1")
                .description("Description du produit1")
                .image("imageProduit1")
                .name("nomProduit1")
                .price(BigDecimal.TEN)
                .quantity(5)
                .version(3)
                .internalReference(UUID.randomUUID())
                .build();

        jpaProductAdapter.save(productSaved);
        
        // WHEN
        var result = jpaProductAdapter.existsByInternalReference(productSaved.getInternalReference());

        // THEN
        Assertions.assertTrue(result);
    }
    
    @DisplayName("Lors de la verification de l'existance du produit par internalReference avec un internalReference absent en bdd, alors false est retourné.")
    @Test
    void shouldReturnFalseWhenExistsByInternalReference() {
        
        // GIVEN
        
        // WHEN
        var result = jpaProductAdapter.existsByInternalReference(UUID.randomUUID());

        // THEN
        Assertions.assertFalse(result);
    }
    
    @DisplayName("Lors de la recherche d'un produit par internalReference avec un internalReference présent en bdd, alors le produit dans un Optional est retourné.")
    @Test
    void shouldReturnProductWhenFindByInternalReference() {
        
        // GIVEN
        Product productSaved = Product.builder()
                .category("categorie")
                .code("code1")
                .description("Description du produit1")
                .image("imageProduit1")
                .name("nomProduit1")
                .price(BigDecimal.TEN)
                .quantity(5)
                .version(3)
                .internalReference(UUID.randomUUID())
                .build();

        jpaProductAdapter.save(productSaved);
        
        // WHEN
        var result = jpaProductAdapter.findByInternalReference(productSaved.getInternalReference());

        // THEN
        Assertions.assertTrue(productSaved.equals(result.get()));
    }
    
    @DisplayName("Lors de la recherche d'un produit par internalReference avec un internalReference absent en bdd, alors Optional.empty() est retourné.")
    @Test
    void shouldReturnEmptyWhenFindByInternalReference() {
        
        // GIVEN
        
        // WHEN
        var result = jpaProductAdapter.findByInternalReference(UUID.randomUUID());

        // THEN
        Assertions.assertEquals(Optional.empty(), result);
    }
    
    @DisplayName("Lors de la recherche du catalogue, alors le catalogue est retourné.")
    @Test
    void shouldReturnProductsWhenFindAll() {
        
        // GIVEN
        Product product1Saved = Product.builder()
                .category("categorie")
                .code("code1")
                .description("Description du produit1")
                .image("imageProduit1")
                .name("nomProduit1")
                .price(BigDecimal.TEN)
                .quantity(5)
                .version(3)
                .internalReference(UUID.randomUUID())
                .build();
        
        Product product2Saved = Product.builder()
                .category("categorie")
                .code("code2")
                .description("Description du produit2")
                .image("imageProduit2")
                .name("nomProduit2")
                .price(BigDecimal.TEN)
                .quantity(5)
                .version(3)
                .internalReference(UUID.randomUUID())
                .build();

        jpaProductAdapter.save(product1Saved);
        jpaProductAdapter.save(product2Saved);
        
        // WHEN
        var result = jpaProductAdapter.findAll();

        // THEN
        Assertions.assertEquals(2, result.size());
    }
        
    @DisplayName("Lors de la création d'un produit, le produit est sauvegardé")
    @Test
    void shouldDeleteProduct() {
        
        // GIVEN
        Product productSaved = Product.builder()
                .category("categorie")
                .code("code1")
                .description("Description du produit1")
                .image("imageProduit1")
                .name("nomProduit1")
                .price(BigDecimal.TEN)
                .quantity(5)
                .version(0)
                .internalReference(UUID.randomUUID())
                .build();

        // WHEN
        jpaProductAdapter.deleteByInternalReference(productSaved.getInternalReference());

        // THEN
        Assertions.assertFalse(jpaProductRepository.existsByInternalReference(productSaved.getInternalReference()));
    }
}
