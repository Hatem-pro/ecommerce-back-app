package com.hh.ecommerce.persistence.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hh.ecommerce.persistence.user.entity.UserEntity;

/**
 * Interface JpaRepository pour la gestion des utilisateurs.
 */
public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {

    /**
     * Vérifie l'existance d'un utilisateur via son 'email'.
     * 
     * @param email {@link String}
     * @return {@link boolean}
     */
    boolean existsByEmail(String email);
    
    /**
     * Recherche un utilisateur via son 'email'.
     * 
     * @param email {@link String}
     * @return {@link Optional} de {@link UserEntity}
     */
    Optional<UserEntity> findByEmail(String email);
}
