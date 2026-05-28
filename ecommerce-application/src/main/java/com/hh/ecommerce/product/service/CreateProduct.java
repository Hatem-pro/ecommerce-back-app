package com.hh.ecommerce.product.service;

import com.hh.ecommerce.product.model.CreateProductCommand;
import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.input.ICreateProduct;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Implémentation de {@link ICreateProduct}.
 */
public class CreateProduct implements ICreateProduct {
    
    /** Port vers la gestion des produits de la couche infra. */
    private IProductRepositoryPort productRepository;
    
    private IProductChecker productChecker;
    
    /**
     * Constructeur.
     * 
     * @param productRepository {@link IProductRepositoryPort}
     * @param productChecker {@link IProductChecker}
     */
    public CreateProduct(IProductRepositoryPort productRepository, IProductChecker productChecker) {
        this.productRepository = productRepository;
        this.productChecker = productChecker;
    }
    
    /** {@inheritDoc} */
    @Override
    public Product createProduct(CreateProductCommand productCommand) {
        
        var product = Product.builder()
                .category(productCommand.category())
                .code(productCommand.code())
                .description(productCommand.description())
                .image(productCommand.image())
                .name(productCommand.name())
                .price(productCommand.price())
                .quantity(productCommand.quantity())
                .build();
        
        productChecker.checkNameAndCode(product);
        
        productRepository.save(product);
        return product;
    }
}
