package com.hh.ecommerce.persistence.product.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hh.ecommerce.persistence.product.entity.ProductEntity;

/**
 * Interface JpaRepository pour la gestion des produits.
 */
public interface JpaProductRepository extends JpaRepository<ProductEntity, Long>  {

    /**
     * Supression d'un produit par 'internalReference'.
     * 
     * @param internalReference {@link UUID}
     */
    void deleteByInternalReference(UUID internalReference);

    /**
     * Vérifie l'existance d'un produit via son 'code'.
     * 
     * @param code {@link String}
     * @return {@link boolean}
     */
    boolean existsByCode(String code);

    /**
     * Vérifie l'existance d'un produit via son 'internalReference'.
     * 
     * @param internalReference {@link UUID}
     * @return {@link boolean}
     */
    boolean existsByInternalReference(UUID internalReference);

    /**
     * Vérifie l'existance d'un produit via son 'name'.
     * 
     * @param name {@link String}
     * @return {@link boolean}
     */
    boolean existsByName(String name);

    /**
     * Recherche un produit par 'internalReference'.
     * 
     * @param internalReference {@link UUID}
     * @return {@link Optional} de {@link ProductEntity}
     */
    Optional<ProductEntity> findByInternalReference(UUID internalReference);
}
