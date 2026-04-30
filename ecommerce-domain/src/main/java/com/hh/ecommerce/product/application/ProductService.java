package com.hh.ecommerce.product.application;

import java.util.List;
import java.util.UUID;

import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.exception.ProductCodeAlreadyExistsException;
import com.hh.ecommerce.product.exception.ProductNameAlreadyExistsException;
import com.hh.ecommerce.product.model.CreateProductCommand;
import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.input.ICreateProduct;
import com.hh.ecommerce.product.port.input.IDeleteProduct;
import com.hh.ecommerce.product.port.input.IGetProducts;
import com.hh.ecommerce.product.port.input.IUpdateStockProduct;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

/**
 * Implémentation des cas d'utilisation liés à la gestion des produits : {@link ICreateProduct}, {@link IGetProducts}, {@link IUpdateStockProduct}, {@link IDeleteProduct}
 */
public class ProductService implements ICreateProduct, IGetProducts, IUpdateStockProduct, IDeleteProduct {
    
    /** Port vers la gestion des produits de la couche infra */
    private IProductRepositoryPort productRepository;
    
    /**
     * Constructeur de classe
     * @param productRepository : {@link IProductRepositoryPort}
     */
    public ProductService(IProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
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
        
        if(productRepository.existsByName(productCommand.name())) {
            throw new ProductNameAlreadyExistsException(productCommand.name());
        }
        
        if(productRepository.existsByCode(productCommand.code())) {
            throw new ProductCodeAlreadyExistsException(productCommand.code());
        }
        
        productRepository.save(product);
        return product;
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

    /** {@inheritDoc} */
    @Override
    public List<Product> get() {
        return productRepository.findAll();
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
