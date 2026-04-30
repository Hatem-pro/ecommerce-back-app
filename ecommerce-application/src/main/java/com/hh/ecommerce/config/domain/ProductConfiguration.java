package com.hh.ecommerce.config.domain;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hh.ecommerce.product.application.ProductService;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;


@Configuration
public class ProductConfiguration {

    @Bean
    public ProductService productService(IProductRepositoryPort productRepositoryPort) {
        return new ProductService(productRepositoryPort);
    }
}
