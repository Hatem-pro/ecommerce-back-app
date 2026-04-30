package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.BusinessException;

public class UserNotFoundException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = 1L;

    public UserNotFoundException(String email) {
        super("Utilisateur '%s' non trouvé.".formatted(email), "USER_NOT_FOUND");
    }
}
