package com.hh.ecommerce.user.model;

import java.util.UUID;

import com.hh.ecommerce.user.exception.MissingUserDataException;
import com.hh.ecommerce.user.exception.UserIllegalStateException;

/**
 * Domaine: Utilisateur.
 */
public class User {
    
    /** Référence interne de l'utilisateur. */
    private final UUID internalReference;

    /** Nom d'utilisateur. */
    private final String username;
    
    /** Email de l'utilisateur. */
    private final String email;
    
    /** Mot de passe crypté. */
    private final String password;
    
    /** Panier de l'utilisateur. */
    private final Cart cart;
    
    /** Donnée technique : Vaut true dès qu'une modification a été apporté sur l'objet courant. */
    private boolean isDirty = false;
    
    /** Version de l'instance. */
    private long version;

    private User(Builder builder) {
        this.internalReference = builder.internalReference;
        this.username = builder.username;
        this.email = builder.email;
        this.password = builder.password;
        this.version = builder.version;
        this.cart = builder.cart;
    }
    
    /**
     * Ajoute une quantité d'un produit au panier du user.
     * 
     * @param productInternalReference {@link UUID}
     * @param quantity int
     */
    public void addProductToUserCart(UUID productInternalReference, int quantity) {
        
        cart.addProductQuantity(productInternalReference, quantity);
        updateVersion();
    }
    
    /**
     * Retire une quantité d'un produit au panier du user.
     * 
     * @param productInternalReference {@link UUID}
     * @param quantity int
     */
    public void removeProductFromUserCart(UUID productInternalReference, int quantity) {

        cart.removeProductQuantity(productInternalReference, quantity);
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
    
    /**
     * Redéfinition de la méthode equals : Vérifie l'égalité des champs.
     * 
     * @param other {@link User}
     * @return boolean
     */
    public boolean equals(User other) {
        var res = this.internalReference.equals(other.internalReference) 
                && this.email.equals(other.email)
                && this.username.equals(other.username)
                && this.password.equals(other.password);
        
        return res;
    }
    
    /**
     * Getter de internalReference.
     * 
     * @return {@link UUID}
     */
    public UUID getInternalReference() {
        return internalReference;
    }

    /**
     * Getter de username.
     * 
     * @return {@link String}
     */
    public String getUsername() {
        return username;
    }

    /**
     * Getter de email.
     * 
     * @return {@link String}
     */
    public String getEmail() {
        return email;
    }

    /**
     * Getter de password.
     * 
     * @return {@link String}
     */
    public String getPassword() {
        return password;
    }

    /**
     * Getter de cart.
     * 
     * @return {@link Cart}
     */
    public Cart getCart() {
        return cart;
    }

    /**
     * Getter de version.
     * 
     * @return {@link long}
     */
    public long getVersion() {
        return version;
    }

    /**
     * Initialise un Builder de la classe pour la création d'un utilisateur.
     * 
     * @return {@link Builder}
     */
    public static Builder createNew() {
        return new Builder()
                .cart(Cart.builder().build())
                .internalReference(UUID.randomUUID())
                .version(1L);
    }
    
    /**
     * Initialise un Builder de la classe pour récupérer un utilisateur existant.
     * 
     * @return {@link Builder}
     */
    public static Builder fromPersistence(UUID internalReference, Long version, Cart cart) {
        
        UserIllegalStateException.checkPresence(internalReference, "internalReference");
        UserIllegalStateException.checkPresence(cart, "cart");
        UserIllegalStateException.checkPresence(version, "version");
        
        return new Builder()
                .cart(cart)
                .internalReference(internalReference)
                .version(version.longValue());
    }
    
    /**
     * Builder de la classe {@link User}.
     */
    public static class Builder {
        
        private UUID internalReference;
        private String username;
        private String email;
        private String password;
        private Cart cart;
        private long version;
        
        /**
         * Ajoute 'username' au builder.
         * 
         * @param username {@link String}
         * @return {@link Builder}
         */
        public Builder username(String username) {
            this.username = username;
            return this;
        }
        
        /**
         * Ajoute 'email' au builder.
         * 
         * @param email {@link String}
         * @return {@link Builder}
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }
        
        /**
         * Ajoute 'password' au builder.
         * 
         * @param password {@link String}
         * @return {@link Builder}
         */
        public Builder password(String password) {
            this.password = password;
            return this;
        }
        
        private Builder internalReference(UUID internalReference) {
            this.internalReference = internalReference;
            return this;
        }
        
        private Builder cart(Cart cart) {
            this.cart = cart;
            return this;
        }
        
        private Builder version(long version) {
            this.version = version;
            return this;
        }
        
        /**
         * Initialise le {@link User}.
         * 
         * @return {@link User}
         */
        public User build() {
            
            MissingUserDataException.checkPresence(this.email, "email");
            MissingUserDataException.checkPresence(this.password, "password");
            MissingUserDataException.checkPresence(this.username, "username");
            
            return new User(this);
        }
    }
}
