package com.hh.ecommerce.persistence.user.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Classe entity pour un panier.
 */
@Entity
@Table(name = "carts")
@Getter
@Setter
public class CartEntity {

    /** Identifiant technique du panier. */
    @Id
    private Long id;

    /** Utilisateur associé au panier. */
    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private UserEntity user;

    /** Contenu du panier. */
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItemEntity> items = new ArrayList<>();
    
    /**
     * Redefinition du setter de items pour ne pas perdre la liaison entre chaque éléments du panier et le panier.
     * 
     * @param items Liste de {@link CartItemEntity}
     */
    public void setItems(List<CartItemEntity> items) {
        this.items = items;
        if(items != null) {
            items.forEach(item -> {
                item.setCart(this);
            });
        }
    }
}
