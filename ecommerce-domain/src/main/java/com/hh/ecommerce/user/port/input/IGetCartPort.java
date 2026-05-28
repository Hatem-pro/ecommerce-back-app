package com.hh.ecommerce.user.port.input;

import com.hh.ecommerce.user.model.Cart;

/**
 * Port d'entrée du cas d'utilisation : Récupérer le panier de l'utilisateur.
 */
public interface IGetCartPort {

    /**
     * Permet de recuperer le panier de l'utilisateur.
     * 
     * @param email {@link String} contenant l'email de l'utilisateur
     * @return {@link Cart} le panier de l'utilisateur
     */
    Cart execute(String email);
}
