package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.TechnicalException;

/**
 * {@link TechnicalException} exception spécifique : Généré lorsque un utilisateur se retrouve avec des données non valide.
 */
public class UserIllegalStateException extends TechnicalException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = 1L;

    private UserIllegalStateException(String fieldName) {
        super("Tentative de création d'un user corrompu : Le champ '%s' doit être initialisé.".formatted(fieldName),
                "ILLEGAL_USER_STATE");
    }
    
    /**
     * Vérifie la présence d'une donnée et génère une {@link UserIllegalStateException} si absente.
     * 
     * @param value {@link Object} contenant la donnée concernée.
     * @param fieldName {@link String}
     */
    public static void checkPresence(Object value, String fieldName) {
        if (value == null || (value instanceof String s && s.isBlank())) {
            throw new UserIllegalStateException(fieldName);
        }
    }
}
