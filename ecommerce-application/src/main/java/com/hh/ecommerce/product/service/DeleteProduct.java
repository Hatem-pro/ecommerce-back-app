package com.hh.ecommerce.product.service;

import java.util.UUID;

import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.port.input.IDeleteProduct;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Implémentation de {@link IDeleteProduct}.
 */
public class DeleteProduct implements IDeleteProduct {

    /** Port vers la gestion des produits de la couche infra. */
    private IProductRepositoryPort productRepository;
    
    /**
     * Constructeur.
     * 
     * @param productRepository {@link IProductRepositoryPort}
     */
    public DeleteProduct(IProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
    }
    
    /** {@inheritDoc} */
    @Override
    public void delete(UUID internalReference) {
        
        if(!productRepository.existsByInternalReference(internalReference)) {
            throw new ProductNotFoundException(internalReference);
        }
            
        productRepository.deleteByInternalReference(internalReference);
    }
}
