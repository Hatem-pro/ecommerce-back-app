package com.hh.ecommerce.user.model;

import java.util.UUID;

import com.hh.ecommerce.user.exception.InvalidCartQuantityException;


/**
 * Un produit dans le panier
 */
public class CartItem {

    /** Référence interne du produit */
    private final UUID productInternalReference;
    
    /** Quantité présente dans le panier */ 
    private int quantity;
    
    private CartItem(Builder builder) {
        this.productInternalReference = builder.productInternalReference;
        this.quantity = builder.quantity;
    }
    
    /**
     * Ajoute une quantité à la quantié existante
     * 
     * @param quantity int
     */
    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }
    
    /**
     * Retire une quantité à la quantité existante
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
    
    public UUID getProductInternalReference() {
        return productInternalReference;
    }

    public Integer getQuantity() {
        return quantity;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        
        private UUID productInternalReference;
        private int quantity;
        
        public Builder productInternalReference(UUID productInternalReference) {
            this.productInternalReference = productInternalReference;
            return this;
        }
        
        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }
        
        public CartItem build() {
            return new CartItem(this);
        }
    }
}
