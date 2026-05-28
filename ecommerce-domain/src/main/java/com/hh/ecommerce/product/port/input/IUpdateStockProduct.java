package com.hh.ecommerce.product.port.input;

import java.util.UUID;

/**
 * Interface dédiée au cas d'utilisation de gestion du stock d'un produit du catalogue.
 */
public interface IUpdateStockProduct {

    /**
     * Permet d'ajouter une quantité de produit à la quantité existante.
     * 
     * @param internalReference : Référence interne du {@link Product} concerné
     * @param quantity : La quantité à ajouter à la quantité existante
     */
    void increaseStock(UUID internalReference, int quantity);

    /**
     * Permet de retirer une quantité de produit à la quantité existante.
     * 
     * @param internalReference : Référence interne du {@link Product} concerné
     * @param quantity : La quantité à retirer de la quantité existante
     */
    void decreaseStock(UUID internalReference, int quantity);
}
