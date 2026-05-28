package com.hh.ecommerce.user.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.hh.ecommerce.common.exception.InvalidArgumentQuantityException;
import com.hh.ecommerce.user.exception.InvalidCartQuantityException;

/**
 * Domaine panier.
 */
public class Cart {

    private final List<CartItem> items;

    /**
     * Constructeur.
     */
    public Cart() {
        this.items = new ArrayList<>();
    }

    private Cart(Builder builder) {
        this.items = builder.items;
    }

    /**
     * Ajoute une quantité d'un produit au panier.
     * 
     * @param productInternalReference {@link UUID}
     * @param quantity int
     */
    public void addProductQuantity(UUID productInternalReference, int quantity) {
        
        if(quantity < 0) {
            throw new InvalidArgumentQuantityException(quantity);
        }

        var optionalItem = items.stream()
                .filter(item -> item.getProductInternalReference().equals(productInternalReference))
                .findFirst();

        if (optionalItem.isPresent()) {
            optionalItem.get().addQuantity(quantity);
        } else {
            var itemToAdd = CartItem.builder()
                    .productInternalReference(productInternalReference)
                    .quantity(quantity)
                    .build();

            items.add(itemToAdd);
        }
    }
    
    /**
     * Retire une quantité d'un produit au panier.
     * 
     * @param productInternalReference {@link UUID}
     * @param quantity int
     */
    public void removeProductQuantity(UUID productInternalReference, int quantity) {

        if(quantity < 0) {
            throw new InvalidArgumentQuantityException(quantity);
        }

        var optionalItem = items.stream()
                .filter(item -> item.getProductInternalReference().equals(productInternalReference))
                .findFirst();

        if(optionalItem.isEmpty()) {
            throw new InvalidCartQuantityException(-quantity);
        }
        
        if(optionalItem.get().getQuantity() - quantity == 0) {
            items.remove(optionalItem.get());
        } else {
            optionalItem.get().removeQuantity(quantity);
        }
    }
    
    /**
     * Getter de 'items'.
     * 
     * @return Liste de {@link CartItem}
     */
    public List<CartItem> getItems() {
        return items;
    }
    
    /**
     * Initialise le buildeur de la classe {@link Cart}.
     * 
     * @return {@link Builder}
     */
    public static Builder builder() {
        return new Builder();
    }
    
    /**
     * Builder de {@link Cart}.
     */
    public static class Builder {
        
        private List<CartItem> items;
        
        /**
         * Ajoute 'items' au builder.
         * 
         * @param items Liste de {@link CartItem}
         * @return {@link Builder}
         */
        public Builder items(List<CartItem> items) {
            this.items = items;
            return this;
        }
        
        /**
         * Initialise le {@link Cart}.
         * 
         * @return {@link Cart}
         */
        public Cart build() {
            
            if(this.items == null) {
                this.items = new ArrayList<>();
            }
            
            return new Cart(this);
        }
    }
}
