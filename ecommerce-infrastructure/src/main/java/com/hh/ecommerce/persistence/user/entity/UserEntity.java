package com.hh.ecommerce.persistence.user.entity;

import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

/**
 * Classe entity pour un utilisateur.
 */
@Entity
@Table(name = "users")
@Getter
@Setter
public class UserEntity {

    /** Identifiant technique de l'utilisateur. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /** Référence interne. */
    @Column(unique = true, nullable = false, updatable = false)
    private UUID internalReference;

    /** Email de l'utilisateur. */
    @Column(unique = true, nullable = false)
    private String email;
    
    /** Nom d'utilisateur de l'utilisateur. */
    @Column(nullable = false)
    private String username;
    
    /** Mot de passe crypté. */
    @Column(nullable = false)
    private String password;
    
    /** Version de l'entité sauvegardée. */
    @Version
    @Column(nullable = false)
    private Long version;

    /** Panier de l'utilisateur. */
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private CartEntity cart;
    
    /**
     * Redefinition du setter du panier pour ne pas perdre le lien entre l'utilisateur et son panier.
     * 
     * @param cart {@link CartEntity}
     */
    public void setCart(CartEntity cart) {
        this.cart = cart;
        if (cart != null) {
            cart.setUser(this);
        }
    }
}
