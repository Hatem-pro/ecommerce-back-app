package com.hh.ecommerce.config.domain;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hh.ecommerce.product.port.input.ICreateProduct;
import com.hh.ecommerce.product.port.input.IDeleteProduct;
import com.hh.ecommerce.product.port.input.IGetProducts;
import com.hh.ecommerce.product.port.input.IUpdateStockProduct;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;
import com.hh.ecommerce.product.service.CreateProduct;
import com.hh.ecommerce.product.service.DeleteProduct;
import com.hh.ecommerce.product.service.GetProducts;
import com.hh.ecommerce.product.service.IProductChecker;
import com.hh.ecommerce.product.service.ProductChecker;
import com.hh.ecommerce.product.service.UpdateStockProduct;

/**
 * Configuration des beans pour le domain 'Product'.
 */
@Configuration
public class ProductConfiguration {
    
    /**
     * Initialisation du bean {@link IProductChecker}.
     * 
     * @param productRepositoryPort {@link IProductRepositoryPort}
     * @return {@link IProductChecker}
     */
    @Bean
    public IProductChecker productChecker(IProductRepositoryPort productRepositoryPort) {
        return new ProductChecker(productRepositoryPort);
    }
    
    /**
     * Initialisation du bean {@link ICreateProduct}.
     * 
     * @param productRepositoryPort {@link IProductRepositoryPort}
     * @param productChecker {@link IProductChecker}
     * @return {@link ICreateProduct}
     */
    @Bean
    public ICreateProduct createProduct(IProductRepositoryPort productRepositoryPort, IProductChecker productChecker) {
        return new CreateProduct(productRepositoryPort, productChecker);
    }
    
    /**
     * Initialisation du bean {@link IDeleteProduct}.
     * 
     * @param productRepositoryPort {@link IProductRepositoryPort}
     * @return {@link IDeleteProduct}
     */
    @Bean
    public IDeleteProduct deleteProduct(IProductRepositoryPort productRepositoryPort) {
        return new DeleteProduct(productRepositoryPort);
    }
    
    /**
     * Initialisation du bean {@link IGetProducts}.
     * 
     * @param productRepositoryPort {@link IProductRepositoryPort}
     * @return {@link IGetProducts}
     */
    @Bean
    public IGetProducts getProducts(IProductRepositoryPort productRepositoryPort) {
        return new GetProducts(productRepositoryPort);
    }

    /**
     * Initialisation du bean {@link IUpdateStockProduct}.
     * 
     * @param productRepositoryPort {@link IProductRepositoryPort}
     * @return {@link IUpdateStockProduct}
     */
    @Bean
    public IUpdateStockProduct updateStockProduct(IProductRepositoryPort productRepositoryPort) {
        return new UpdateStockProduct(productRepositoryPort);
    }
}
