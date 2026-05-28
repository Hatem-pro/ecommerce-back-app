package com.hh.ecommerce.product.exception;

import java.math.BigDecimal;

import com.hh.ecommerce.common.exception.BusinessException;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque le prix fournie pour un produit est invalide. 
 */
public class InvalidProductPriceException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = 398889302678798456L;

    /**
     * Constructeur.
     * 
     * @param price {@link BigDecimal}
     */
    public InvalidProductPriceException(BigDecimal price) {
        super("Le prix '%s' du produit est invalide.".formatted(price.toPlainString()), "INVALID_PRODUCT_PRICE");
    }
}
