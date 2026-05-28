package com.hh.ecommerce.user.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;

import com.hh.ecommerce.user.dto.UserDto;
import com.hh.ecommerce.user.model.User;

/**
 * Mapper permettant la transformation de {@link User} en {@link UserDto}.
 */
@Mapper(componentModel = "spring", uses = {CartItemMapper.class}, nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface UserDtoMapper {

    /**
     * Transforme un {@link User} en {@link UserDto}.
     * 
     * @param model {@link User}
     * @return {@link UserDto}
     */
    @Mapping(source = "cart.items", target = "cart")
    UserDto toDto(User model);
}
