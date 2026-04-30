package com.hh.ecommerce.user.model;

import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.common.exception.InvalidArgumentQuantityException;
import com.hh.ecommerce.user.exception.InvalidCartQuantityException;

/**
 * Tests unitaires sur les regles metier qui concerne {@link Cart}
 */
@ExtendWith(MockitoExtension.class)
class CartUnitTest {

    @DisplayName("Lors de l'ajout d'un produit déjà existant dans le panier, alors l'element du produit concerné est mis à jour en ajoutant la quantité demandé")
    @Test
    void shouldUpdateCartItem() {
        
        // GIVEN
        var quantity1 = 5;
        var quantity2 = 5;
        var productInternalReference = UUID.randomUUID();
        var cart = Cart.builder().build();
        cart.addProductQuantity(productInternalReference, quantity1);

        // WHEN
        cart.addProductQuantity(productInternalReference, quantity2);
        
        Assertions.assertEquals(1, cart.getItems().size());
        Assertions.assertEquals(quantity1 + quantity2, cart.getItems().get(0).getQuantity());
    }
    
    @DisplayName("Lors de l'ajout d'un produit non existant dans le panier, alors un nouvel élément est créé avec la quantité demandé")
    @Test
    void shouldAddNewItem() {
        
        // GIVEN
        var quantity1 = 5;
        var quantity2 = 3;
        var productInternalReference1 = UUID.randomUUID();
        var productInternalReference2 = UUID.randomUUID();
        var cart = Cart.builder().build();
        cart.addProductQuantity(productInternalReference1, quantity1);

        // WHEN
        cart.addProductQuantity(productInternalReference2, quantity2);
        
        Assertions.assertEquals(2, cart.getItems().size());
        
        var optionalItem = cart.getItems().stream()
                .filter(item -> item.getProductInternalReference().equals(productInternalReference2))
                .findFirst();
        Assertions.assertTrue(optionalItem.isPresent());
        Assertions.assertEquals(quantity2, optionalItem.get().getQuantity());
    }
    
    @DisplayName("Lors de l'ajout d'un produit avec une quantité negative, alors une InvalidQuantityException est levée")
    @Test
    void shouldThrowsInvalidQuantityException() {
        
        // GIVEN
        var quantity1 = -5;
        var productInternalReference = UUID.randomUUID();
        var cart = Cart.builder().build();
        
        // WHEN THEN
        Assertions.assertThrows(InvalidArgumentQuantityException.class, () -> cart.addProductQuantity(productInternalReference, quantity1));
    }
    
    @DisplayName("Lors du retrait d'un produit avec une quantité negative, alors une InvalidQuantityException est levée")
    @Test
    void shouldThrowsInvalidQuantityExceptionWhenRemove() {
        
        // GIVEN
        var quantity1 = -5;
        var productInternalReference = UUID.randomUUID();
        var cart = Cart.builder().build();
        
        // WHEN THEN
        Assertions.assertThrows(InvalidArgumentQuantityException.class, () -> cart.removeProductQuantity(productInternalReference, quantity1));
    }

    @DisplayName("Lors du retrait d'un produit qui n'est pas dans le panier alors une InvalidCartQuantityException est levée")
    @Test
    void shouldThrowsInvalidCartQuantityException() {
     
        // GIVEN
        var cart = Cart.builder().build();
        var productInternalReference = UUID.randomUUID();
        int quantityToRemove = 3;
        
        
        // WHEN THEN
        Assertions.assertThrows(InvalidCartQuantityException.class, () -> cart.removeProductQuantity(productInternalReference, quantityToRemove));
    }
    
    @DisplayName("Lors du retrait de la quantité exacte du produit dans le panier alors l'element est retiré du panier")
    @Test
    void shouldDeleteItem() {
     
        // GIVEN
        var cart = Cart.builder().build();
        var productInternalReference = UUID.randomUUID();
        int quantityToRemove = 3;
        
        cart.addProductQuantity(productInternalReference, quantityToRemove);
        
        // WHEN
        cart.removeProductQuantity(productInternalReference, quantityToRemove);
        
        // THEN
        Assertions.assertTrue(cart.getItems().isEmpty());
    }
}
