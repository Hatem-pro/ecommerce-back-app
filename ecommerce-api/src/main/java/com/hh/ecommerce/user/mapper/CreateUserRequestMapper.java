package com.hh.ecommerce.user.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

import com.hh.ecommerce.user.dto.CreateUserRequestDto;
import com.hh.ecommerce.user.model.CreateUserCommand;


/**
 * Mapper permettant la transformation de {@link CreateUserRequestDto} en {@link CreateUserCommand}.
 */
@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface CreateUserRequestMapper {

    /**
     * Transforme un {@link CreateUserCommand} en {@link CreateUserRequestDto}.
     * 
     * @param dto {@link CreateUserRequestDto}
     * @return {@link CreateUserCommand}
     */
    CreateUserCommand toModel(CreateUserRequestDto dto);
}
