package com.hh.ecommerce.user.port.input;

import java.util.UUID;

/**
 * Port d'entrée du cas d'utilisation : Ajouter un produit au panier de l'utilisateur.
 */
public interface IAddToCartPort {

    /**
     * Ajoute le produit au panier de l'utilisateur avec la quantité demandé.
     * 
     * @param email {@link String} email de l'utilisateur
     * @param productInternalReference {@link UUID} référence interne du produit
     * @param quantity int la quantité à ajouter dans le panier
     */
    void execute(String email, UUID productInternalReference, int quantity);
}
