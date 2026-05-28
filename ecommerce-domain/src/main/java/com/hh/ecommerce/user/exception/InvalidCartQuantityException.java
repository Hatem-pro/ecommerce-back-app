package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.BusinessException;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque la quantité de produit dans un panier est invalide. 
 */
public class InvalidCartQuantityException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = 1L;

    /**
     * Constructeur.
     * 
     * @param quantity int
     */
    public InvalidCartQuantityException(int quantity) {
        super("La quantité '%d' du produit dans le panier est invalide.".formatted(quantity), "INVALID_CART_QUANTITY");
    }

}
