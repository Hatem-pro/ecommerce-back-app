package com.hh.ecommerce.product.service;

import java.util.UUID;

import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.port.input.IUpdateStockProduct;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Implémentation de {@link IUpdateStockProduct}.
 */
public class UpdateStockProduct implements IUpdateStockProduct {

    /** Port vers la gestion des produits de la couche infra. */
    private IProductRepositoryPort productRepository;
    
    /**
     * Constructeur.
     * 
     * @param productRepository {@link IProductRepositoryPort}
     */
    public UpdateStockProduct(IProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
    }
    
    /** {@inheritDoc} */
    @Override
    public void increaseStock(UUID internalReference, int quantity) {
        
        var optionalConcernedProduct = productRepository.findByInternalReference(internalReference);
        
        if(optionalConcernedProduct.isEmpty()) {
            throw new ProductNotFoundException(internalReference);
        }
        
        optionalConcernedProduct.get().increaseStock(quantity);
        
        productRepository.save(optionalConcernedProduct.get());
    }

    /** {@inheritDoc} */
    @Override
    public void decreaseStock(UUID internalReference, int quantity) {

        var optionalConcernedProduct = productRepository.findByInternalReference(internalReference);
        
        if(optionalConcernedProduct.isEmpty()) {
            throw new ProductNotFoundException(internalReference);
        }
        
        optionalConcernedProduct.get().decreaseStock(quantity);
        
        productRepository.save(optionalConcernedProduct.get());
    }
}
