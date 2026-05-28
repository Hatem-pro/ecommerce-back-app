package com.hh.ecommerce.product.exception;

import com.hh.ecommerce.common.exception.BusinessException;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque on tente de créer un produit avec un code 
 * déjà existante.
 */
public class ProductCodeAlreadyExistsException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = -8460229109451789913L;

    /**
     * Constructeur.
     * 
     * @param code {@link String}
     */
    public ProductCodeAlreadyExistsException(String code) {
        super("Le code '%s' du produit existe déjà.".formatted(code), "PRODUCT_CODE_ALREADY_EXISTS");
    }
}
