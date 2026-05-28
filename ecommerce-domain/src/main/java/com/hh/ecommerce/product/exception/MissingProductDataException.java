package com.hh.ecommerce.product.exception;

import com.hh.ecommerce.common.exception.BusinessException;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque une donnée pour un produit est manquante. 
 */
public class MissingProductDataException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = -1294657407406396880L;

    private MissingProductDataException(String fieldName) {
        super("Le champ '%s' du produit est absent.".formatted(fieldName), "MISSING_PRODUCT_DATA");
    }
    
    /**
     * Vérifie la présence d'une donnée et génère une {@link MissingProductDataException} si absente.
     * 
     * @param value {@link Object} contenant la donnée concernée.
     * @param fieldName {@link String}
     */
    public static void checkPresence(Object value, String fieldName) {
        if (value == null || (value instanceof String s && s.isBlank())) {
            throw new MissingProductDataException(fieldName);
        }
    }
}
