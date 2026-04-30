package com.hh.ecommerce.product.model;

import java.math.BigDecimal;
import java.util.UUID;

import com.hh.ecommerce.common.exception.InvalidArgumentQuantityException;
import com.hh.ecommerce.product.exception.InvalidProductPriceException;
import com.hh.ecommerce.product.exception.InvalidProductQuantityException;
import com.hh.ecommerce.product.exception.MissingProductDataException;

public class Product {

    /** Référence interne du produit */
    private final UUID internalReference;

    /** Code du produit */
    private final String code;

    /** Identifiant fonctionnel du produit */
    private final String name;

    /** Description du produit */
    private final String description;

    /** Identifiant permettant de retrouver l'image dans un gestionnaire de fichier */
    private final String image;

    /** Catégorie de produit */
    private final String category;

    /** Prix du produit */
    private final BigDecimal price;

    /** Quantité disponible */
    private int quantity;

    /** Note attribuée au produit allant de 0 à 5 */
    // private final Integer rating;

    /** Version de l'instance */
    private long version;
    
    /** Donnée technique : Vaut true dès qu'une modification a été apporté sur l'objet courant */
    private boolean isDirty = false;

    private Product(Builder builder) {
        this.internalReference = builder.internalReference;
        this.code = builder.code;
        this.name = builder.name;
        this.description = builder.description;
        this.image = builder.image;
        this.category = builder.category;
        this.price = builder.price;
        this.quantity = builder.quantity;
        this.version = builder.version;
    }
    
    /**
     * Ajoute une quantité à la quantité existante.
     * @param quantity : int contenant la quantité à ajouter.
     */
    public void increaseStock(int quantity) {
        
        if(quantity < 0) {
            throw new InvalidArgumentQuantityException(quantity);
        }
        
        this.quantity += quantity;
        updateVersion();
    }
    
    /**
     * Retire une quantité à la quantité existante.
     * @param quantity : int contenant la quantité à ajouter.
     */
    public void decreaseStock(int quantity) {
        
        if(quantity < 0) {
            throw new InvalidArgumentQuantityException(quantity);
        }
        
        this.quantity -= quantity;
        
        if(this.quantity < 0) {
            throw new InvalidProductQuantityException(this.quantity);
        }
        updateVersion();
    }
    
    /**
     * Permet de s’assurer qu’on incrémente la version de 1 s’il y a un changement.
     * ATTENTION : Cette méthode doit être utilisée dans chaque méthode qui modifie l’objet courant.
     */
    private void updateVersion() {
        if(!isDirty) {
           this.version++; 
           this.isDirty = true;
        }
    }

    public UUID getInternalReference() {
        return internalReference;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getImage() {
        return image;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public long getVersion() {
        return version;
    }
    
    public boolean equals(Product other) {
        return this.internalReference.equals(other.internalReference) &&
                this.code.equals(other.code) &&
                this.name.equals(other.name) &&
                this.description.equals(other.description) &&
                this.image.equals(other.image) &&
                this.category.equals(other.category) &&
                this.price.equals(other.price) &&
                this.quantity == other.quantity &&
                this.version == other.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private UUID internalReference;
        private String code;
        private String name;
        private String description;
        private String image;
        private String category;
        private BigDecimal price;
        private int quantity;
        private long version;

        public Builder internalReference(UUID internalReference) {
            this.internalReference = internalReference;
            return this;
        }

        public Builder code(String code) {
            this.code = code;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder image(String image) {
            this.image = image;
            return this;
        }

        public Builder category(String category) {
            this.category = category;
            return this;
        }

        public Builder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder version(long version) {
            this.version = version;
            return this;
        }

        public Product build() {

            MissingProductDataException.checkPresence(category, "category");
            MissingProductDataException.checkPresence(code, "code");
            MissingProductDataException.checkPresence(description, "description");
            MissingProductDataException.checkPresence(image, "image");
            MissingProductDataException.checkPresence(name, "name");
            MissingProductDataException.checkPresence(price, "price");

            if (this.price.compareTo(BigDecimal.ZERO) <= 0) {
                throw new InvalidProductPriceException(this.price);
            }
            
            if (this.quantity < 0) {
                throw new InvalidProductQuantityException(this.quantity);
            }

            if (this.internalReference == null) {
                this.internalReference = UUID.randomUUID();
                this.version = 1L;
            }

            return new Product(this);
        }
    }
}
