package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.TechnicalException;

public class UserIllegalStateException extends TechnicalException {

    /** serialVersionUID */
    private static final long serialVersionUID = 1L;

    private UserIllegalStateException(String fieldName) {
        super("Tentative de création d'un user corrompu : Le champ '%s' doit être initialisé.".formatted(fieldName), "ILLEGAL_USER_STATE");
    }
    
    public static void checkPresence(Object value, String fieldName) {
        if (value == null || (value instanceof String s && s.isBlank())) {
            throw new UserIllegalStateException(fieldName);
        }
    }
}
