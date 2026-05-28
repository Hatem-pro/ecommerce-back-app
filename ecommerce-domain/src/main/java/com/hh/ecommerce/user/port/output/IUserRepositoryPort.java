package com.hh.ecommerce.user.port.output;

import java.util.Optional;

import com.hh.ecommerce.user.model.User;

/**
 * Port de sortie pour la persistance des utilisateurs.
 */
public interface IUserRepositoryPort {

    /**
     * Vérifie l'existance d'un utilisateur via l'email.
     * 
     * @param email {@link String}
     * @return boolean
     */
    boolean existsByEmail(String email);
    
    /**
     * Recherche un utilisateur via son email.
     * 
     * @param email {@link String}
     * @return {@link Optional} de {@link User}
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Crée ou met à jour un utilisateur.
     * 
     * @param user {@link User}
     */
    void save(User user);
}
