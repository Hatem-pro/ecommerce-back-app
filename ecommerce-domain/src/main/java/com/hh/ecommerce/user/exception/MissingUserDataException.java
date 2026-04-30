package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.BusinessException;

public class MissingUserDataException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = 1L;

    public MissingUserDataException(String fieldName) {
        super("Le champ '%s' du user est absent.".formatted(fieldName), "MISSING_USER_DATA");
    }
    
    public static void checkPresence(Object value, String fieldName) {
        if (value == null || (value instanceof String s && s.isBlank())) {
            throw new MissingUserDataException(fieldName);
        }
    }
}
