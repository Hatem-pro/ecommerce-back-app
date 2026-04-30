package com.hh.ecommerce.user.model;

import java.util.UUID;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.user.exception.MissingUserDataException;
import com.hh.ecommerce.user.exception.UserIllegalStateException;

/**
 * Tests unitaires de  {@link User}
 */
@ExtendWith(MockitoExtension.class)
class UserUnitTest {

    @DisplayName("Lors de la création de l'utilisateur si tous les champs sont renseignés, alors User est retourné")
    @Test
    void shouldReturnUser() {
        
        // GIVEN
        var email = "username@exemple.com";
        var password = "password";
        var username = "Username";
        
        // WHEN
        var userOut = User.createNew()
                .email(email)
                .password(password)
                .username(username)
                .build();
        
        // THEN
        Assertions.assertEquals(email, userOut.getEmail());
        Assertions.assertEquals(password, userOut.getPassword());
        Assertions.assertEquals(username, userOut.getUsername());
        Assertions.assertNotNull(userOut.getCart());
        Assertions.assertNotNull(userOut.getCart().getItems());
        Assertions.assertEquals(0, userOut.getCart().getItems().size());
        Assertions.assertEquals(1L, userOut.getVersion());
    }
    
    @DisplayName("Lors de la création de l'utilisateur si tous les champs ne sont pas renseignés, alors une MissingUserDataException est levée")
    @ParameterizedTest
    @MethodSource("provideInvalidCommands")
    void shouldThrowsMissingUserDataException(CreateUserCommand userCommand) {
        
     // WHEN THEN
        Assertions.assertThrows(MissingUserDataException.class, () -> User.createNew()
                .email(userCommand.email())
                .password(userCommand.password())
                .username(userCommand.username())
                .build());
    }
    
    private static Stream<CreateUserCommand> provideInvalidCommands() {
        var email = "email@exemple.com";
        var username = "Username";
        var password = "password";
        
        return Stream.of(
                new CreateUserCommand(null, email, password),
                new CreateUserCommand(username, null, password),
                new CreateUserCommand(username, email, null));
    }
    
    @DisplayName("Lors du chargement d'un utilisateur si tous les champs technique ne sont pas renseignés, alors une UserIllegalStateException est levée")
    @Test
    void shouldThrowsUserIllegalStateException() {
        
        // WHEN THEN
        Assertions.assertThrows(UserIllegalStateException.class, () -> User.fromPersistence(null, 3L, Cart.builder().build()));
        Assertions.assertThrows(UserIllegalStateException.class, () -> User.fromPersistence(UUID.randomUUID(), null, Cart.builder().build()));
        Assertions.assertThrows(UserIllegalStateException.class, () -> User.fromPersistence(UUID.randomUUID(), 3L, null));
    }
   
}
