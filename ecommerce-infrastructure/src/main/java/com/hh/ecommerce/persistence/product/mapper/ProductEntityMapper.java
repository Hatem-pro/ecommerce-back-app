package com.hh.ecommerce.persistence.product.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValueCheckStrategy;

import com.hh.ecommerce.persistence.product.entity.ProductEntity;
import com.hh.ecommerce.product.model.Product;

/**
 * Mapper permettant la transformation de {@link Product} en {@link ProductEntity} et inversement.
 */
@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface ProductEntityMapper {

    @Mapping(source = "version", target = "version")
    Product toModel(ProductEntity entity);
    
    List<Product> toModels(List<ProductEntity> entityList);
    
    @Mapping(source = "version", target = "version")
    ProductEntity toEntity(Product model);
    
    void updateProductEntity(Product domain, @MappingTarget ProductEntity entity);
}
