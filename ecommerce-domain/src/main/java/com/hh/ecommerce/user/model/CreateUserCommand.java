package com.hh.ecommerce.user.model;

/**
 * Données fournie en entrée pour la création d'un utilisateur.
 */
public record CreateUserCommand(
        String username,
        String email,
        String password) {

}
