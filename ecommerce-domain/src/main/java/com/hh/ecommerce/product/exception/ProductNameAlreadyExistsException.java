package com.hh.ecommerce.product.exception;

import com.hh.ecommerce.common.exception.BusinessException;

public class ProductNameAlreadyExistsException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = 8106502734649756225L;

    public ProductNameAlreadyExistsException(String name) {
        super("Le nom '%s' du produit existe déjà.".formatted(name), "PRODUCT_NAME_ALREADY_EXISTS");
    }

}
