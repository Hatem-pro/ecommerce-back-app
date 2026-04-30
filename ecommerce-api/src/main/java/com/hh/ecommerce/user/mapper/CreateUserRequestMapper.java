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

    CreateUserCommand toModel(CreateUserRequestDto dto);
}
