package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.BusinessException;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque on tente de créer un utilisateur avec une adresse 
 * email déjà existante.
 */
public class UserEmailAlreadyExistsException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = 1L;

    /**
     * Constructeur.
     * 
     * @param email {@link String}
     */
    public UserEmailAlreadyExistsException(String email) {
        super("Le email '%s' du produit existe déjà.".formatted(email), "USER_EMAIL_ALREADY_EXISTS");
    }
}
