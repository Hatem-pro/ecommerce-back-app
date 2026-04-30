package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.BusinessException;

public class UserEmailAlreadyExistsException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = 1L;

    public UserEmailAlreadyExistsException(String email) {
        super("Le email '%s' du produit existe déjà.".formatted(email), "USER_EMAIL_ALREADY_EXISTS");
    }
}
