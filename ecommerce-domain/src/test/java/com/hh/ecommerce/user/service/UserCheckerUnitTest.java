package com.hh.ecommerce.user.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hh.ecommerce.user.exception.UserEmailAlreadyExistsException;
import com.hh.ecommerce.user.model.User;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

/**
 * Tests unitaires de {@link UserChecker}
 */
@ExtendWith(MockitoExtension.class)
class UserCheckerUnitTest {

    @Mock
    private IUserRepositoryPort userRepository;
    
    /** Classe testé */
    private UserChecker userChecker;
    
    @BeforeEach
    void setUp() {
        this.userChecker = new UserChecker(userRepository);
    }
    
    @DisplayName("Si l'email fourni n'est pas déjà existant pour un utilisateur, alors rien ne se passe")
    @Test
    void shouldDoNothing() {
        
        // GIVEN
        var user = User.createNew()
                .username("username")
                .email("email@exemple.com")
                .password("pwd")
                .build();
        
        // stub
        Mockito.when(userRepository.existsByEmail(ArgumentMatchers.any())).thenReturn(false);
        
        // WHEN
        userChecker.checkEmail(user);
        
        // THEN
        Mockito.verify(userRepository).existsByEmail(user.getEmail());
    }
    
    @DisplayName("Si l'email fourni est déjà existant pour un utilisateur, alors une UserEmailAlreadyExistsException est levée")
    @Test
    void shouldThrowsUserEmailAlreadyExistsException() {
        
        // GIVEN
        var user = User.createNew()
                .username("username")
                .email("email@exemple.com")
                .password("pwd")
                .build();
        
        // stub
        Mockito.when(userRepository.existsByEmail(ArgumentMatchers.any())).thenReturn(true);
        
        // WHEN THEN
        Assertions.assertThrows(UserEmailAlreadyExistsException.class, () -> userChecker.checkEmail(user));
    }
}
