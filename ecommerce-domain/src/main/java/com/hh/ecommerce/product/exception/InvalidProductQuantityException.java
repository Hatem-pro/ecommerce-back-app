package com.hh.ecommerce.product.exception;

import com.hh.ecommerce.common.exception.BusinessException;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque la quantité pour un produit est négative. 
 */
public class InvalidProductQuantityException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = -5041491338090995702L;

    /**
     * Constructeur.
     * 
     * @param quantity int
     */
    public InvalidProductQuantityException(int quantity) {
        super("La quantité '%d' du produit est invalide.".formatted(quantity), "INVALID_PRODUCT_QUANTITY");
    }
}
