package com.hh.ecommerce.user.service;

import com.hh.ecommerce.user.exception.UserEmailAlreadyExistsException;
import com.hh.ecommerce.user.model.User;

/**
 * Service domaine User : Règles métier de vérification.
 */
public interface IUserChecker {

    /**
     * Génère une {@link UserEmailAlreadyExistsException} si l'email fournie existe déjà pour un autre utilisateur.
     * 
     * @param user {@link User}
     */
    void checkEmail(User user);
}
