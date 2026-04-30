package com.hh.ecommerce.product.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.hh.ecommerce.product.dto.ProductDto;
import com.hh.ecommerce.product.model.Product;

/**
 * Mapper permettant la transformation de {@link ProductDto} en {@link Product} et inversement.
 */
@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface ProductDtoMapper {

    Product toModel(ProductDto dto);
    
    ProductDto toDto(Product model);
    
    List<ProductDto> toDtos(List<Product> model);
}
