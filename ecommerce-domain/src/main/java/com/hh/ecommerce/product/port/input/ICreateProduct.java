package com.hh.ecommerce.product.port.input;

import com.hh.ecommerce.product.model.CreateProductCommand;
import com.hh.ecommerce.product.model.Product;

/**
 * Interface dédiée au cas d'utilisation de création d'un nouveau produit dans le catalogue.
 */
public interface ICreateProduct {

    /**
     * Permet la creation d'un produit.
     * 
     * @param productCommand : {@link CreateProductCommand} contenant les données du produit à créer
     * @return {@link Product} créé
     */
    Product createProduct(CreateProductCommand productCommand);
}
