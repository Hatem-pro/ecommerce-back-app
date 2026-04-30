package com.hh.ecommerce.user.adapter;

import org.springframework.stereotype.Component;

import com.hh.ecommerce.user.dto.CreateUserRequestDto;
import com.hh.ecommerce.user.dto.UserDto;
import com.hh.ecommerce.user.mapper.CreateUserRequestMapper;
import com.hh.ecommerce.user.mapper.UserDtoMapper;
import com.hh.ecommerce.user.port.input.ICreateUserPort;

@Component
public class UserWebAdapter {

    private ICreateUserPort createUserPort;
    
    private CreateUserRequestMapper createUserRequestMapper;
    
    private UserDtoMapper userMapper;
    
    public UserWebAdapter(ICreateUserPort createUserPort,
            CreateUserRequestMapper createUserRequestMapper,
            UserDtoMapper userMapper) {
        
        this.createUserPort = createUserPort;
        this.createUserRequestMapper = createUserRequestMapper;
        this.userMapper = userMapper;
    }
    
    public UserDto createUser(CreateUserRequestDto createUserRequestDto) {

        var createUserCommand = createUserRequestMapper.toModel(createUserRequestDto);
        var userDto = createUserPort.execute(createUserCommand);
        return userMapper.toDto(userDto);
    }
}
