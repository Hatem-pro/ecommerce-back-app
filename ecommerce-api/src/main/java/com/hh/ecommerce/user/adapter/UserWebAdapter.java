package com.hh.ecommerce.user.adapter;

import org.springframework.stereotype.Component;

import com.hh.ecommerce.user.dto.CreateUserRequestDto;
import com.hh.ecommerce.user.dto.UserDto;
import com.hh.ecommerce.user.mapper.CreateUserRequestMapper;
import com.hh.ecommerce.user.mapper.UserDtoMapper;
import com.hh.ecommerce.user.port.input.ICreateUserPort;

/**
 * Adapteur permettant la liaison entre la couche API et la couche APPLICATION pour les cas
 * d'utilisations liés au 'User'.
 */
@Component
public class UserWebAdapter {

    private ICreateUserPort createUserPort;
    
    private CreateUserRequestMapper createUserRequestMapper;
    
    private UserDtoMapper userMapper;
    
    /**
     * Constructeur.
     * 
     * @param createUserPort {@link ICreateUserPort}
     * @param createUserRequestMapper {@link CreateUserRequestMapper}
     * @param userMapper {@link UserDtoMapper}
     */
    public UserWebAdapter(ICreateUserPort createUserPort,
            CreateUserRequestMapper createUserRequestMapper,
            UserDtoMapper userMapper) {
        
        this.createUserPort = createUserPort;
        this.createUserRequestMapper = createUserRequestMapper;
        this.userMapper = userMapper;
    }
    
    /**
     * Adapteur pour le cas d'utilisation : Création s'un utilisateur.
     * 
     * @param createUserRequestDto {@link CreateUserRequestDto}
     * @return {@link UserDto}
     */
    public UserDto createUser(CreateUserRequestDto createUserRequestDto) {

        var createUserCommand = createUserRequestMapper.toModel(createUserRequestDto);
        var userDto = createUserPort.execute(createUserCommand);
        return userMapper.toDto(userDto);
    }
}
