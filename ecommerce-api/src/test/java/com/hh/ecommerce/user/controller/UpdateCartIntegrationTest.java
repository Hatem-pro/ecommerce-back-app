package com.hh.ecommerce.user.controller;

import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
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
import com.hh.ecommerce.user.adapter.CartWebAdapter;
import com.hh.ecommerce.user.exception.InvalidCartQuantityException;
import com.hh.ecommerce.user.exception.UserNotFoundException;
import com.hh.ecommerce.user.mapper.CartItemMapperImpl;
import com.hh.ecommerce.user.port.input.IAddToCartPort;
import com.hh.ecommerce.user.port.input.IGetCartPort;
import com.hh.ecommerce.user.port.input.IRemoveFromCartPort;

@WebMvcTest(CartController.class)
@Import({CartWebAdapter.class, CartItemMapperImpl.class})
public class UpdateCartIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private IGetCartPort getCart;
    
    @MockBean
    private IAddToCartPort addToCart;
    
    @MockBean
    private IRemoveFromCartPort removeFromCart;
    
    @DisplayName("Quand on demande à ajouter une quantité de produit dans le panier, alors le panier est mis à jour et le code http 204 est retourné.")
    @Test
    void shoulAddToCartAndReturn204() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = 4;
        var email = "toto@exemple.com";
        var json = "{ \"email\": \"%s\", \"quantity\": %d }".formatted(email, quantity);

        // WHEN & THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/cart/items/{uuid}", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isNoContent());

        Mockito.verify(addToCart).execute(email, internalReference, quantity);
    }
    
    @DisplayName("Quand on demande à retirer une quantité de produit dans le panier, alors le panier est mis à jour et le code http 204 est retourné.")
    @Test
    void shouldRemoveFromCartAndReturn204() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = -4;
        var email = "toto@exemple.com";
        var json = "{ \"email\": \"%s\", \"quantity\": %d }".formatted(email, quantity);

        // WHEN & THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/cart/items/{uuid}", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isNoContent());

        Mockito.verify(removeFromCart).execute(email, internalReference, Math.abs(quantity));
    }
    
    @DisplayName("Quand on demande à augmenter le stock d'un utilisateur qui n'existe pas, alors la mis à jour échoue et le code http 404 est retourné.")
    @Test
    void shouldReturn404() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = 5;
        var email = "toto@exemple.com";
        var json = "{ \"email\": \"%s\", \"quantity\": %d }".formatted(email, quantity);

        // stub
        Mockito.doThrow(new UserNotFoundException(email)).when(addToCart).execute(email, internalReference, quantity);
        
        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/cart/items/{uuid}", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isNotFound());

        Mockito.verify(addToCart).execute(email, internalReference, quantity);
    }
    
    @DisplayName("Quand on demande à augmenter le stock d'un produit dans le panier, alors la mis à jour échoue et le code http 404 est retourné.")
    @Test
    void shouldReturn404WhenProductNotFound() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = 5;
        var email = "toto@exemple.com";
        var json = "{ \"email\": \"%s\", \"quantity\": %d }".formatted(email, quantity);

        // stub
        Mockito.doThrow(new ProductNotFoundException(internalReference)).when(addToCart).execute(email, internalReference, quantity);
        
        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/cart/items/{uuid}", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isNotFound());

        Mockito.verify(addToCart).execute(email, internalReference, quantity);
    }
    
    @DisplayName("Quand on demande à diminuer la quantité d'un produit qui se retrouve avec une quantité négative dans le panier, "
            + "alors la mis à jour échoue et le code http 400 est retourné.")
    @Test
    void shouldReturn400WhenInvalidCartQuantityException() throws Exception {
        
        // GIVEN
        var internalReference = UUID.randomUUID();
        var quantity = -5;
        var email = "toto@exemple.com";
        var json = "{ \"email\": \"%s\", \"quantity\": %d }".formatted(email, quantity);

        // stub
        Mockito.doThrow(new InvalidCartQuantityException(-3)).when(removeFromCart).execute(email, internalReference, Math.abs(quantity));
        
        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/cart/items/{uuid}", internalReference)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());

        Mockito.verify(removeFromCart).execute(email, internalReference, Math.abs(quantity));
    }
}
