package com.hh.ecommerce.user.application;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;
import com.hh.ecommerce.user.exception.UserNotFoundException;
import com.hh.ecommerce.user.model.User;
import com.hh.ecommerce.user.port.input.IRemoveFromCartPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;


/**
 * Tests unitaires liés au cas d'utilisation spécifié par l'interface {@link IRemoveFromCartPort}
 */
@ExtendWith(MockitoExtension.class)
public class RemoveFromCartUnitTest {

    @Mock
    private IUserRepositoryPort userRepository;

    @Mock
    private IProductRepositoryPort productRepository;
    
    /** Cas d'utilisation testé */
    private IRemoveFromCartPort removeFromCart;
    
    @BeforeEach
    void setUp() {
        this.removeFromCart = new RemoveFromCart(userRepository, productRepository);
    }

    @DisplayName("Lors du retrait d'une quantité d'un produit au panier d'un user, la version et le panier du user sont mis à jour")
    @Test
    void shouldUpdateUser() {
        
        // GIVEN
        String email = "toto@exemple.com";
        UUID productInternalReference = UUID.randomUUID();
        int quantityAdded = 5;
        var user = User.createNew().email(email).password("password").username("username").build();
        long initialVersion = user.getVersion();
        user.addProductToUserCart(productInternalReference, quantityAdded);
        
        int quantityToRemove = 3;
        
        // stub
        Mockito.when(productRepository.existsByInternalReference(productInternalReference)).thenReturn(true);
        Mockito.when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        
        // WHEN
        removeFromCart.execute(email, productInternalReference, quantityToRemove);
        
        // THEN
        var captor = ArgumentCaptor.forClass(User.class);
        Mockito.verify(userRepository).save(captor.capture());
        
        Assertions.assertSame(user, captor.getValue());
        Assertions.assertEquals(initialVersion + 1, captor.getValue().getVersion());
        Assertions.assertEquals(email, captor.getValue().getEmail());
        Assertions.assertEquals(1, captor.getValue().getCart().getItems().size());
        Assertions.assertEquals(quantityAdded - quantityToRemove, captor.getValue().getCart().getItems().get(0).getQuantity());
        Assertions.assertEquals(productInternalReference, captor.getValue().getCart().getItems().get(0).getProductInternalReference());
    }
    
    
    
    @DisplayName("Lors du retrait d'un produit qui n'est pas dans le catalogue alors une ProductNotFoundException est levée")
    @Test
    void shouldThrowsProductNotFoundException() {
     
        // GIVEN
        String email = "toto@exemple.com";
        UUID productInternalReference = UUID.randomUUID();
        int quantity = 5;
        
        // stub
        Mockito.when(productRepository.existsByInternalReference(productInternalReference)).thenReturn(false);
        
        // WHEN THEN
        Assertions.assertThrows(ProductNotFoundException.class, () -> removeFromCart.execute(email, productInternalReference, quantity));
        
        Mockito.verify(userRepository, Mockito.never()).save(ArgumentMatchers.any());
    }
    
    @DisplayName("Lors du retrait d'un produit a un user inexistant alors une UserNotFoundException est levée")
    @Test
    void shouldThrowsUserNotFoundException() {
        
        // GIVEN
        String email = "toto@exemple.com";
        UUID productInternalReference = UUID.randomUUID();
        int quantity = 5;
        
        // stub
        Mockito.when(productRepository.existsByInternalReference(productInternalReference)).thenReturn(true);
        Mockito.when(userRepository.findByEmail(email)).thenReturn(Optional.empty());
        
        // WHEN THEN
        Assertions.assertThrows(UserNotFoundException.class, () -> removeFromCart.execute(email, productInternalReference, quantity));
        
        Mockito.verify(userRepository, Mockito.never()).save(ArgumentMatchers.any());
    }
    
    
 // TODO Quand un produit est retiré du panier d'un user, alors le stock du produit concerné aumente de la quantité retiré
}
