package com.hh.ecommerce.product.service;

import com.hh.ecommerce.product.exception.ProductCodeAlreadyExistsException;
import com.hh.ecommerce.product.exception.ProductNameAlreadyExistsException;
import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Implémentation de {@link IProductChecker}.
 */
public class ProductChecker implements IProductChecker {

    private IProductRepositoryPort productRepository;
    
    /**
     * Constructeur.
     * 
     * @param productRepository {@link IProductRepositoryPort}
     */
    public ProductChecker(IProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
    }
    
    /** {@inheritDoc} */
    @Override
    public void checkNameAndCode(Product product) {

        if(productRepository.existsByName(product.getName())) {
            throw new ProductNameAlreadyExistsException(product.getName());
        }
        
        if(productRepository.existsByCode(product.getCode())) {
            throw new ProductCodeAlreadyExistsException(product.getCode());
        }
    }
}
