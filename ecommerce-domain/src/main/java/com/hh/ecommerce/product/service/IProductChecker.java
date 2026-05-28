package com.hh.ecommerce.product.service;

import com.hh.ecommerce.product.model.Product;

/**
 * Service domaine Product : Règles métier de vérification.
 */
public interface IProductChecker {

    /**
     * Génère une {@link ProductCodeAlreadyExistsException} si le code fournie existe déjà pour un autre produit
     * ou une {@link ProductNameAlreadyExistsException} si le nom fournie existe déjà pour un autre produit.
     * 
     * @param product {@link Product}
     */
    void checkNameAndCode(Product product);
}
