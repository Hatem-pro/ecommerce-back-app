package com.hh.ecommerce.user.exception;

import com.hh.ecommerce.common.exception.BusinessException;

public class InvalidCartQuantityException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = 1L;

    public InvalidCartQuantityException(int quantity) {
        super("La quantité '%d' du produit dans le panier est invalide.".formatted(quantity), "INVALID_CART_QUANTITY");
    }

}
