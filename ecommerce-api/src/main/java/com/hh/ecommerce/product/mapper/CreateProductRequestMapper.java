package com.hh.ecommerce.product.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.hh.ecommerce.product.dto.CreateProductRequestDto;
import com.hh.ecommerce.product.model.CreateProductCommand;

/**
 * Mapper permettant la transformation de {@link CreateProductRequestDto} en {@link CreateProductCommand}.
 */
@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface CreateProductRequestMapper {

    /**
     * Transforme un {@link CreateProductRequestDto} en {@link CreateProductCommand}.
     * 
     * @param dto {@link CreateProductRequestDto}
     * @return {@link CreateProductCommand}
     */
    CreateProductCommand toModel(CreateProductRequestDto dto);
}
