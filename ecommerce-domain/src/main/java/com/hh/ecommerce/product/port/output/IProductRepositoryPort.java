package com.hh.ecommerce.product.port.output;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.hh.ecommerce.product.model.Product;

/**
 * Port de sortie pour la persistance des produits.
 */
public interface IProductRepositoryPort {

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
     * Récupère tous les produits.
     * 
     * @return Liste de {@link Product}
     */
    List<Product> findAll();
    
    /**
     * Recherche un produit par 'internalReference'.
     * 
     * @param internalReference {@link UUID}
     * @return {@link Optional} de {@link Product}
     */
    Optional<Product> findByInternalReference(UUID internalReference);
    
    /**
     * Crée ou met à jour un produit.
     * 
     * @param product {@link Product}
     */
    void save(Product product);    
}
 