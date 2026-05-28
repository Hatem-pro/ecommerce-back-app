package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.BusinessException;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque on recherche un utilisateur via email non existant. 
 */
public class UserNotFoundException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = 1L;

    /**
     * Constructeur.
     * 
     * @param email {@link String}
     */
    public UserNotFoundException(String email) {
        super("Utilisateur '%s' non trouvé.".formatted(email), "USER_NOT_FOUND");
    }
}
