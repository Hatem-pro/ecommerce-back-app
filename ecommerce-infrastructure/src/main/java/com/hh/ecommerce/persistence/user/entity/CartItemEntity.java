package com.hh.ecommerce.persistence.user.entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Classe entity pour un élément du panier.
 */
@Entity
@Table(name = "cart_items")
@Getter
@Setter
public class CartItemEntity {

    /** Identifiant technique de l'élément du panier. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Le panier associé. */
    @ManyToOne
    @JoinColumn(name = "cart_id")
    private CartEntity cart;

    /** Référence interne du produit. */
    private UUID productReference;

    /** Quantité du produit dans le panier. */
    private Integer quantity;
}
