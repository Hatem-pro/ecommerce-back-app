package com.hh.ecommerce.user.controller;

import java.util.UUID;

import org.hamcrest.Matchers;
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

import com.hh.ecommerce.user.adapter.CartWebAdapter;
import com.hh.ecommerce.user.mapper.CartItemMapperImpl;
import com.hh.ecommerce.user.model.Cart;
import com.hh.ecommerce.user.port.input.IAddToCartPort;
import com.hh.ecommerce.user.port.input.IGetCartPort;
import com.hh.ecommerce.user.port.input.IRemoveFromCartPort;


@WebMvcTest(CartController.class)
@Import({CartWebAdapter.class, CartItemMapperImpl.class})
public class GetCartIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private IGetCartPort getCart;
    
    @MockBean
    private IAddToCartPort addToCart;
    
    @MockBean
    private IRemoveFromCartPort removeFromCart;
    
    @DisplayName("Lorsqu'on recherche le panier d'un utilisateur, alors le panier est renvoyé avec un code http 200")
    @Test
    void shouldReturn200() throws Exception {
        
        // GIVEN
        var productRef = UUID.randomUUID();
        var quantity = 4;
        var cart = Cart.builder().build();
        cart.addProductQuantity(productRef, quantity);
        var email = "email@exemple.com";
        
        // stub
        Mockito.when(getCart.execute(email)).thenReturn(cart);
        
        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.get("/api/cart/items")
                .param("email", email)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$", Matchers.hasSize(1)))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].productInternalReference", Matchers.is(productRef.toString())))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].quantity", Matchers.is(quantity)));
        
        Mockito.verify(getCart).execute(email);
    }
}
