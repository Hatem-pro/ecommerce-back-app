package com.hh.ecommerce.user.application;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.user.exception.UserNotFoundException;
import com.hh.ecommerce.user.model.User;
import com.hh.ecommerce.user.port.input.IGetCartPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

/**
 * Tests unitaires liés au cas d'utilisation spécifié par l'interface {@link IGetCartPort}
 */
@ExtendWith(MockitoExtension.class)
public class GetCartUnitTest {

    @Mock
    private IUserRepositoryPort userRepository;
    
    /** Cas d'utilisation testé */
    private IGetCartPort getCart;
    
    @BeforeEach
    void setUp() {
        this.getCart = new GetCart(userRepository);
    }
    
    @DisplayName("Lors de la récupération du panier, le panier est récupéré et retourné")
    @Test
    void shouldReturnCart() {
        
        // GIVEN
        String email = "toto@exemple.com";
        var user = User.createNew().email(email).password("password").username("username").build();
        
        // stub
        Mockito.when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        
        // WHEN
        var cart = getCart.execute(email);
        
        // THEN
        Assertions.assertSame(user.getCart(), cart);
    }
    
    @DisplayName("Lors de la récupération du panier d'un user inexisant, alors une UserNotFoundException est levée")
    @Test
    void shouldThrowsUserNotFoundException() {
        
        // GIVEN
        String email = "toto@exemple.com";
        
        // stub
        Mockito.when(userRepository.findByEmail(email)).thenReturn(Optional.empty());
        
        // WHEN THEN
        Assertions.assertThrows(UserNotFoundException.class, () -> getCart.execute(email));
    }
}
