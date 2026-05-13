package com.hh.ecommerce.user.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.hh.ecommerce.user.dto.CartItemDto;
import com.hh.ecommerce.user.model.CartItem;

/**
 * Mapper permettant la transformation de {@link CartItem} en {@link CartItemDto}.
 */
@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface CartItemMapper {

    /**
     * Transforme une liste de {@link CartItem} en liste de {@link CartItemDto}.
     * 
     * @param models {@link CartItem}
     * @return Liste de {@link CartItemDto}
     */
    List<CartItemDto> toDtos(List<CartItem> models);
}
