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

    /**
     * Transformation d'un {@link ProductEntity} en {@link Product}.
     * 
     * @param entity {@link ProductEntity}
     * @return {@link Product}
     */
    @Mapping(source = "version", target = "version")
    Product toModel(ProductEntity entity);
    
    /**
     * Transformation d'une liste de {@link ProductEntity} en une liste de {@link Product}.
     * 
     * @param entityList Liste de {@link ProductEntity}
     * @return Liste de {@link Product}
     */
    List<Product> toModels(List<ProductEntity> entityList);
    
    /**
     * Transformation d'un {@link Product} en {@link ProductEntity}.
     * 
     * @param model {@link Product}
     * @return {@link ProductEntity}
     */
    @Mapping(source = "version", target = "version")
    ProductEntity toEntity(Product model);
    
    /**
     * Met à jour le {@link ProductEntity} fourni avec le {@link Product} fourni.
     * 
     * @param domain {@link Product}
     * @param entity {@link ProductEntity}
     */
    void updateProductEntity(Product domain, @MappingTarget ProductEntity entity);
}
