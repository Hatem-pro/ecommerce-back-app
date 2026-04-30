package com.hh.ecommerce.persistence.user.adapter;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.hh.ecommerce.persistence.user.entity.UserEntity;
import com.hh.ecommerce.persistence.user.mapper.CartItemEntityMapper;
import com.hh.ecommerce.persistence.user.mapper.CartEntityMapper;
import com.hh.ecommerce.persistence.user.mapper.UserEntityMapper;
import com.hh.ecommerce.persistence.user.repository.JpaUserRepository;
import com.hh.ecommerce.user.model.User;

@DataJpaTest
@Import({JpaUserAdapter.class, UserEntityMapper.class, CartEntityMapper.class, CartItemEntityMapper.class})
public class JpaUserAdapterIntegrationTest {

    @Autowired
    private JpaUserAdapter jpaUserAdapter;
    
    @Autowired
    private JpaUserRepository jpaUserRepository;
    
    @DisplayName("Lors de la création d'un user, le user est sauvegardé")
    @Test
    void shouldSaveUser() {
        
        // GIVEN
        var email = "toto@exemple.com";
        var username = "Username";
        var password = "cryptedPassword";
        
        User usertToSave = User.createNew()
                .email(email)
                .username(username)
                .password(password)
                .build();

        // WHEN
        jpaUserAdapter.save(usertToSave);

        // THEN
        Optional<UserEntity> entityInDb = jpaUserRepository.findByEmail(usertToSave.getEmail());
        Assertions.assertTrue(entityInDb.isPresent());
        Assertions.assertEquals(usertToSave.getUsername(), entityInDb.get().getUsername());
        Assertions.assertEquals(usertToSave.getPassword(), entityInDb.get().getPassword());
        Assertions.assertNotNull(entityInDb.get().getId());
        Assertions.assertNotNull(entityInDb.get().getInternalReference());
        Assertions.assertNotNull(entityInDb.get().getCart());
    }

    @DisplayName("Lors de la verification de l'existance d'un user par email avec un email déjà présent pour un autre user, alors true est retourné.")
    @Test
    void shouldReturnTrueWhenExistsByEmail() {
        
        // GIVEN
        var email = "toto@exemple.com";
        var username = "Username";
        var password = "cryptedPassword";
        
        User userSaved = User.createNew()
                .email(email)
                .username(username)
                .password(password)
                .build();

        jpaUserAdapter.save(userSaved);
        
        // WHEN
        var result = jpaUserAdapter.existsByEmail(userSaved.getEmail());

        // THEN
        Assertions.assertTrue(result);
    }
    
    @DisplayName("Lors de la verification de l'existance du user par email avec un email absent en bdd, alors false est retourné.")
    @Test
    void shouldReturnFalseWhenExistsByEmail() {
        
        // GIVEN
        
        // WHEN
        var result = jpaUserAdapter.existsByEmail("email");

        // THEN
        Assertions.assertFalse(result);
    }
    
    @DisplayName("Lors de la recherche d'un user par email avec un email présent en bdd, alors le produit dans un Optional est retourné.")
    @Test
    void shouldReturnUsertWhenFindByEmail() {
        
        // GIVEN
        var email = "toto@exemple.com";
        var username = "Username";
        var password = "cryptedPassword";
        
        User userSaved = User.createNew()
                .email(email)
                .username(username)
                .password(password)
                .build();

        jpaUserAdapter.save(userSaved);
        
        // WHEN
        var result = jpaUserAdapter.findByEmail(userSaved.getEmail());

        // THEN
        Assertions.assertTrue(userSaved.equals(result.get()));
    }
    
    @DisplayName("Lors de la recherche d'un user par email avec un email absent en bdd, alors le Optional.empty() est retourné.")
    @Test
    void shouldReturnEmptyWhenFindByEmail() {
        
        // GIVEN
        var email = "toto@exemple.com";

        // WHEN
        var result = jpaUserAdapter.findByEmail(email);

        // THEN
        Assertions.assertEquals(Optional.empty(), result);
    }
    
}
