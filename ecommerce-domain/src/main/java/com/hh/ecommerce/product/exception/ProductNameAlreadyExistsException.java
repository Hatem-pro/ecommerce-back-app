package com.hh.ecommerce.product.exception;

import com.hh.ecommerce.common.exception.BusinessException;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque on tente de créer un produit avec un nom 
 * déjà existante.
 */
public class ProductNameAlreadyExistsException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = 8106502734649756225L;

    /**
     * Constructeur.
     * 
     * @param name {@link String}
     */
    public ProductNameAlreadyExistsException(String name) {
        super("Le nom '%s' du produit existe déjà.".formatted(name), "PRODUCT_NAME_ALREADY_EXISTS");
    }

}
