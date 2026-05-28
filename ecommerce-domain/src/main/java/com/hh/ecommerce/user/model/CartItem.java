package com.hh.ecommerce.user.model;

import java.util.UUID;

import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.user.exception.InvalidCartQuantityException;

/**
 * Domaine : élément de panier.
 */
public class CartItem {

    /** Référence interne du produit. */
    private final UUID productInternalReference;
    
    /** Quantité présente dans le panier. */ 
    private int quantity;
    
    private CartItem(Builder builder) {
        this.productInternalReference = builder.productInternalReference;
        this.quantity = builder.quantity;
    }
    
    /**
     * Ajoute une quantité à la quantié existante.
     * 
     * @param quantity int
     */
    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }
    
    /**
     * Retire une quantité à la quantité existante.
     * 
     * @param quantity int
     */
    public void removeQuantity(int quantity) {
        
        var newQuantity = this.quantity - quantity;

        if(newQuantity <= 0) {
            throw new InvalidCartQuantityException(newQuantity);
        } else {
            this.quantity -= quantity;
        }
    }
    
    /**
     * Getter de productInternalReference.
     * 
     * @return {@link UUID}
     */
    public UUID getProductInternalReference() {
        return productInternalReference;
    }

    /**
     * Getter de quantity.
     * 
     * @return {@link Integer}
     */
    public Integer getQuantity() {
        return quantity;
    }
    
    /**
     * Initialise un Builder de la classe.
     * 
     * @return {@link Builder}
     */
    public static Builder builder() {
        return new Builder();
    }
    
    /**
     * Builder de la classe {@link CartItem}.
     */
    public static class Builder {
        
        private UUID productInternalReference;
        private int quantity;
        
        /**
         * Ajoute 'productInternalReference' au builder.
         * 
         * @param productInternalReference {@link UUID}
         * @return {@link Builder}
         */
        public Builder productInternalReference(UUID productInternalReference) {
            this.productInternalReference = productInternalReference;
            return this;
        }
        
        /**
         * Ajoute 'quantity' au builder.
         * 
         * @param quantity {@link int}
         * @return {@link Builder}
         */
        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }
        
        /**
         * Initialise le {@link CartItem}.
         * 
         * @return {@link Product}
         */
        public CartItem build() {
            return new CartItem(this);
        }
    }
}
