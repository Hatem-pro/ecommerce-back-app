package com.hh.ecommerce.user.port.input;

import java.util.UUID;

/**
 * Port d'entrée du cas d'utilisation : Retirer un produit du panier de l'utilisateur
 */
public interface IRemoveFromCartPort {

    /**
     * Retire le produit du panier de l'utilisateur avec la quantité demandé
     * 
     * @param email {@link String} email de l'utilisateur
     * @param productInternalReference {@link UUID} référence interne du produit
     * @param quantity int la quantité à retirer du panier
     */
    void execute(String email, UUID productInternalReference, int quantity);
    
}
