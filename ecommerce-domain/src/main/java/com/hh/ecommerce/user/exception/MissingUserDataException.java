package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.BusinessException;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque une donnée obligatoire pour un utilisateur est absente. 
 */
public class MissingUserDataException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = 1L;

    private MissingUserDataException(String fieldName) {
        super("Le champ '%s' du user est absent.".formatted(fieldName), "MISSING_USER_DATA");
    }
    
    /**
     * Vérifie la présence d'une donnée et génère une {@link MissingUserDataException} si absente.
     * 
     * @param value {@link Object} contenant la donnée concernée.
     * @param fieldName {@link String}
     */
    public static void checkPresence(Object value, String fieldName) {
        if (value == null || (value instanceof String s && s.isBlank())) {
            throw new MissingUserDataException(fieldName);
        }
    }
}
