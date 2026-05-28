package com.hh.ecommerce.user.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.user.model.CreateUserCommand;
import com.hh.ecommerce.user.model.User;
import com.hh.ecommerce.user.port.input.ICreateUserPort;
import com.hh.ecommerce.user.port.output.IPasswordHasherPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

/**
 * Tests unitaires liés au cas d'utilisation spécifié par l'interface {@link ICreateUserPort}
 */
@ExtendWith(MockitoExtension.class)
public class CreateUserUnitTest {

    @Mock
    private IUserRepositoryPort userRepository;
    
    @Mock
    private IPasswordHasherPort passwordHasher;
    
    @Mock
    private UserChecker userChecker;
    
    /** Cas d'utilisation testé */
    private ICreateUserPort createUser;
    
    @BeforeEach
    void setUp() {
        this.createUser = new CreateUser(userRepository, passwordHasher, userChecker);
    }
    
    @DisplayName("Quand on crée un user, alors la sauvegarde du user est lancée avec unr reference, une version, un panier, un password crypté et les autres données d’entrée renseignées.")
    @Test
    void shouldSaveAndReturnUser() {
        
        // GIVEN
        var password = "password";
        var email = "username@exemple.com";
        var userCommand = new CreateUserCommand("Username", email, password);
        
        // stub
        Mockito.when(passwordHasher.hash(password)).thenReturn(password + "hashed");
        
        // WHEN
        var userOut = createUser.execute(userCommand);
        
        // THEN
        var inOrder = Mockito.inOrder(userChecker, userRepository);
        var captor = ArgumentCaptor.forClass(User.class);
        
        // Verifie que le service du domaine a bien été appelé avant la sauvegarde
        inOrder.verify(userChecker).checkEmail(captor.capture());
        inOrder.verify(userRepository).save(captor.getValue());
        
        // Verification des données d'entrée
        Assertions.assertEquals(userCommand.email(), userOut.getEmail());
        Assertions.assertEquals(userCommand.password() + "hashed", userOut.getPassword());
        Assertions.assertEquals(userCommand.username(), userOut.getUsername());
        
        // Verification des données générées
        Assertions.assertSame(captor.getValue(), userOut);
        Assertions.assertNotNull(userOut.getCart());
        Assertions.assertNotNull(userOut.getCart().getItems());
        Assertions.assertEquals(0, userOut.getCart().getItems().size());
        Assertions.assertEquals(captor.getValue().getVersion(), userOut.getVersion());
    }
    
}
