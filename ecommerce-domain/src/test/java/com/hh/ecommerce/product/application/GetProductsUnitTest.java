package com.hh.ecommerce.product.application;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.input.IGetProducts;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Tests unitaires liés au cas d'utilisation spécifié par l'interface {@link IGetProducts}
 */
@ExtendWith(MockitoExtension.class)
class GetProductsUnitTest {

    @Mock
    private IProductRepositoryPort productRepository;

    private IGetProducts getProducts;

    @BeforeEach
    void setUp() {
        this.getProducts = new ProductService(productRepository);
    }

    @DisplayName("Quand on recherche les produits du catalogue, alors le catalogue est récupéré et retourné.")
    @Test
    void shouldReturnAll() {

        // GIVEN
        var catalogExpected = Stream.of(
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
        Mockito.when(productRepository.findAll()).thenReturn(catalogExpected);

        // WHEN
        var result = getProducts.get();

        // THEN
        Assertions.assertSame(catalogExpected, result);
    }
}
