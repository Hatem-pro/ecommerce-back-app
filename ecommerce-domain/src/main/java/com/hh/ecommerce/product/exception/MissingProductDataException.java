package com.hh.ecommerce.product.exception;

import com.hh.ecommerce.common.exception.BusinessException;

public class MissingProductDataException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = -1294657407406396880L;

    public MissingProductDataException(String fieldName) {
        super("Le champ '%s' du produit est absent.".formatted(fieldName), "MISSING_PRODUCT_DATA");
    }
    
    public static void checkPresence(Object value, String fieldName) {
        if (value == null || (value instanceof String s && s.isBlank())) {
            throw new MissingProductDataException(fieldName);
        }
    }
}
