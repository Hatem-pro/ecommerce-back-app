package com.hh.ecommerce.product.exception;

import java.math.BigDecimal;

import com.hh.ecommerce.common.exception.BusinessException;

public class InvalidProductPriceException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = 398889302678798456L;

    public InvalidProductPriceException(BigDecimal price) {
        super("Le prix '%s' du produit est invalide.".formatted(price.toPlainString()), "INVALID_PRODUCT_PRICE");
    }
}
