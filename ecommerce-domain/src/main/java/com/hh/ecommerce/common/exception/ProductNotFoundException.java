package com.hh.ecommerce.common.exception;

import java.util.UUID;

/**
 * {@link BusinessException} exception spécifique : Généré lorsque la référence interne fournie ne correspond à aucun produit. 
 */
public class ProductNotFoundException extends BusinessException {

    /** SerialVersionUID. */
    private static final long serialVersionUID = 966574797142399759L;

    /**
     * Constructeur.
     * 
     * @param internalReference {@link UUID}
     */
    public ProductNotFoundException(UUID internalReference) {
        super("Produit '%s' non trouvé.".formatted(internalReference.toString()), "PRODUCT_NOT_FOUND");
    }
}
