package com.hh.ecommerce.persistence.product.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.hh.ecommerce.persistence.product.mapper.ProductEntityMapper;
import com.hh.ecommerce.persistence.product.repository.JpaProductRepository;
import com.hh.ecommerce.product.model.Product;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
@Transactional
public class JpaProductAdapter implements IProductRepositoryPort {

    private final JpaProductRepository productRepository; 
    
    private final ProductEntityMapper productMapper;

    @Override
    public void deleteByInternalReference(UUID internalReference) {
        
        productRepository.deleteByInternalReference(internalReference);
    }

    @Override
    public boolean existsByCode(String code) {
        return productRepository.existsByCode(code);
    }

    @Override
    public boolean existsByInternalReference(UUID internalReference) {
        return productRepository.existsByInternalReference(internalReference);
    }

    @Override
    public boolean existsByName(String name) {
        return productRepository.existsByName(name);
    }

    @Override
    public List<Product> findAll() {
        
        var productEntityList = productRepository.findAll();
        return productMapper.toModels(productEntityList);
    }

    @Override
    public Optional<Product> findByInternalReference(UUID internalReference) {
        
        var optionalProductEntity = productRepository.findByInternalReference(internalReference);
        return optionalProductEntity.isPresent() ? Optional.of(productMapper.toModel(optionalProductEntity.get())) : Optional.empty();
    }

    @Override
    public void save(Product product) {

        var optionalProductEntity = productRepository.findByInternalReference(product.getInternalReference());
        
        if(optionalProductEntity.isPresent()) {
            productMapper.updateProductEntity(product, optionalProductEntity.get());
            productRepository.save(optionalProductEntity.get());
            
        } else {            
            var productEntity = productMapper.toEntity(product);
            productRepository.save(productEntity);
        }
    }
}
