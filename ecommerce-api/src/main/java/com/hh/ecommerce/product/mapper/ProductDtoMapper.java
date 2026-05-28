package com.hh.ecommerce.product.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.hh.ecommerce.product.dto.ProductDto;
import com.hh.ecommerce.product.model.Product;

/**
 * Mapper permettant la transformation de {@link Product} en {@link ProductDto} et inversement.
 */
@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface ProductDtoMapper {
    
    /**
     * Transforme un {@link Product} en {@link ProductDto}.
     * 
     * @param model {@link Product}
     * @return {@link ProductDto}
     */
    ProductDto toDto(Product model);
    
    /**
     * Transforme une liste de {@link Product} en liste de {@link ProductDto}.
     * 
     * @param model {@link Product}
     * @return Liste de {@link ProductDto}
     */
    List<ProductDto> toDtos(List<Product> model);
}
