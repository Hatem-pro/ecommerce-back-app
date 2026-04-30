package com.hh.ecommerce.common.exception;

import java.util.UUID;

public class ProductNotFoundException extends BusinessException {

    /** serialVersionUID */
    private static final long serialVersionUID = 966574797142399759L;

    public ProductNotFoundException(UUID internalReference) {
        super("Produit '%s' non trouvé.".formatted(internalReference.toString()), "PRODUCT_NOT_FOUND");
    }
}
