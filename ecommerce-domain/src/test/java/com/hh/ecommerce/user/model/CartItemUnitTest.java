package com.hh.ecommerce.user.model;

import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.user.exception.InvalidCartQuantityException;

/**
 * Tests unitaires sur les regles metier qui concerne {@link CartItem}
 */
@ExtendWith(MockitoExtension.class)
class CartItemUnitTest {

    @DisplayName("Lors du retrait d'une quantité plus grande que la quantité présente du produit, alors une InvalidCartQuantityException est levée")
    @Test
    void shouldThrowsInvalidCartQuantityException() {
     
        // GIVEN
        var productInternalReference = UUID.randomUUID();
        int quantityInitial = 2;
        int quantityToRemove = 3;
        var item = CartItem.builder()
                .productInternalReference(productInternalReference)
                .quantity(quantityInitial)
                .build();
        
        // WHEN THEN
        Assertions.assertThrows(InvalidCartQuantityException.class, () -> item.removeQuantity(quantityToRemove));
    }
}
