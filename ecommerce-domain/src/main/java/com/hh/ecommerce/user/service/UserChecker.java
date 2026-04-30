package com.hh.ecommerce.user.service;

import com.hh.ecommerce.user.exception.UserEmailAlreadyExistsException;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

public class UserChecker implements IUserChecker {

    private final IUserRepositoryPort userRepository;
    
    public UserChecker(IUserRepositoryPort userRepository) {
        this.userRepository = userRepository;
    }
    
    public void checkEmail(String email) {
        
        if(userRepository.existsByEmail(email)) {
            throw new UserEmailAlreadyExistsException(email);
        }
    }
}