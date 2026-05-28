package com.hh.ecommerce.product.service;

import java.util.List;

import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.input.IGetProducts;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Implémentation de {@link IGetProducts}.
 */
public class GetProducts implements IGetProducts {

    /** Port vers la gestion des produits de la couche infra. */
    private IProductRepositoryPort productRepository;
    
    /**
     * Constructeur.
     * 
     * @param productRepository {@link IProductRepositoryPort}
     */
    public GetProducts(IProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
    }

    /** {@inheritDoc} */
    @Override
    public List<Product> get() {
        return productRepository.findAll();
    }
}
