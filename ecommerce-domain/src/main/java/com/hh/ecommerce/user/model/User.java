package com.hh.ecommerce.user.model;

import java.util.UUID;

import com.hh.ecommerce.user.exception.MissingUserDataException;
import com.hh.ecommerce.user.exception.UserIllegalStateException;

/**
 * Objet metier pour un utilisateur
 */
public class User {
    
    /** Référence interne de l'utilisateur */
    private final UUID internalReference;

    /** Nom d'utilisateur */
    private final String username;
    
    /** Email de l'utilisateur */
    private final String email;
    
    /** Mot de passe crypté */
    private final String password;
    
    /** Panier de l'utilisateur */
    private final Cart cart;
    
    /** Donnée technique : Vaut true dès qu'une modification a été apporté sur l'objet courant */
    private boolean isDirty = false;
    
    /** Version de l'instance */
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
     * Ajoute une quantité d'un produit au panier du user
     * 
     * @param productInternalReference {@link UUID}
     * @param quantity int
     */
    public void addProductToUserCart(UUID productInternalReference, int quantity) {
        
        cart.addProductQuantity(productInternalReference, quantity);
        updateVersion();
    }
    
    /**
     * Retire une quantité d'un produit au panier du user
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
    
    public boolean equals(User other) {
        var res = this.internalReference.equals(other.internalReference) &&
                this.email.equals(other.email) &&
                this.username.equals(other.username) &&
                this.password.equals(other.password);
        
        return res;
    }
    
    public UUID getInternalReference() {
        return internalReference;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Cart getCart() {
        return cart;
    }

    public long getVersion() {
        return version;
    }

    public static Builder createNew() {
        return new Builder()
                .cart(Cart.builder().build())
                .internalReference(UUID.randomUUID())
                .version(1L);
    }
    
    public static Builder fromPersistence(UUID internalReference, Long version, Cart cart) {
        
        UserIllegalStateException.checkPresence(internalReference, "internalReference");
        UserIllegalStateException.checkPresence(cart, "cart");
        UserIllegalStateException.checkPresence(version, "version");
        
        return new Builder()
                .cart(cart)
                .internalReference(internalReference)
                .version(version.longValue());
    }
    
    public static class Builder {
        
        private UUID internalReference;
        private String username;
        private String email;
        private String password;
        private Cart cart;
        private long version;
        
        public Builder username(String username) {
            this.username = username;
            return this;
        }
        
        public Builder email(String email) {
            this.email = email;
            return this;
        }
        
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
        
        public User build() {
            
            MissingUserDataException.checkPresence(this.email, "email");
            MissingUserDataException.checkPresence(this.password, "password");
            MissingUserDataException.checkPresence(this.username, "username");
            
            return new User(this);
        }
    }
}
