package com.hh.ecommerce.persistence.product.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Classe entity pour un produit.
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductEntity {

    /** Identifiant technique du produit. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /** Code du produit. */
    @Column(unique = true)
    private String code;
    
    /** Identifiant technique du produit. */
    @Column(unique = true)
    private String name;
    
    /** Description du produit. */
    @Column(nullable = false)
    private String description;
    
    /** Identifiant permettant de retrouver l'image. */
    @Column(nullable = false)
    private String image;
    
    /** Catégorie de produit. */
    @Column(nullable = false)
    private String category;
    
    /** Prix du produit. */
    @Column(nullable = false)
    private BigDecimal price;
    
    /** Quantité disponible. */
    @Column(nullable = false)
    private Integer quantity;
    
    /** Référence interne du produit. */
    @Column(unique = true)
    private UUID internalReference;
    
    /** Version du produit. */
    @Column(nullable = false)
    private long version;
}
