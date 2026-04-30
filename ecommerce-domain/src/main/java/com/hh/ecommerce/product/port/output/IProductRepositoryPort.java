package com.hh.ecommerce.product.port.output;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.hh.ecommerce.product.model.Product;

public interface IProductRepositoryPort {

    void deleteByInternalReference(UUID internalReference);
    
    boolean existsByCode(String code);
    
    boolean existsByInternalReference(UUID internalReference);
    
    boolean existsByName(String name);
    
    List<Product> findAll();
    
    Optional<Product> findByInternalReference(UUID internalReference);
    
    void save(Product product);    
}
 