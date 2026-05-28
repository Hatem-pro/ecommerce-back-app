package com.hh.ecommerce.product.port.input;

import java.util.UUID;

/**
 * Interface dédiée au cas d'utilisation de suppression d'un produit du catalogue.
 */
public interface IDeleteProduct {

    /**
     * Supprime un produit du catalogue.
     * 
     * @param internalReference {@link UUID}
     */
    void delete(UUID internalReference);
}
