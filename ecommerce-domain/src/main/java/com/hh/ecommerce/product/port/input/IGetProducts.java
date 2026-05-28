package com.hh.ecommerce.product.port.input;

import java.util.List;

import com.hh.ecommerce.product.model.Product;

/**
 * Interface dédiée au cas d’utilisation de récupération des produits du catalogue.
 */
public interface IGetProducts {

    /**
     * Renvoie tous les produits du catalogue.
     * 
     * @return Liste de {@link Product}
     */
    List<Product> get();
}
