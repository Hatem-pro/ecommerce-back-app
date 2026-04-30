package com.hh.ecommerce.product.exception;

import com.hh.ecommerce.common.exception.BusinessException;

public class ProductCodeAlreadyExistsException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = -8460229109451789913L;

    public ProductCodeAlreadyExistsException(String code) {
        super("Le code '%s' du produit existe déjà.".formatted(code), "PRODUCT_CODE_ALREADY_EXISTS");
    }
}
