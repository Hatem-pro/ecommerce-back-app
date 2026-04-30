package com.hh.ecommerce.product.exception;

import com.hh.ecommerce.common.exception.BusinessException;

public class InvalidProductQuantityException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = -5041491338090995702L;

    public InvalidProductQuantityException(int quantity) {
        super("La quantité '%d' du produit est invalide.".formatted(quantity), "INVALID_PRODUCT_QUANTITY");
    }
}
