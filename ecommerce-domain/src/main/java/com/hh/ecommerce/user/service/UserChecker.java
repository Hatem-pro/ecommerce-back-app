package com.hh.ecommerce.user.service;

import com.hh.ecommerce.user.exception.UserEmailAlreadyExistsException;
import com.hh.ecommerce.user.model.User;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

/**
 * Implémentation de {@link IUserChecker}.
 */
public class UserChecker implements IUserChecker {

    private final IUserRepositoryPort userRepository;
    
    /**
     * Constructeur.
     * 
     * @param userRepository {@link IUserRepositoryPort}
     */
    public UserChecker(IUserRepositoryPort userRepository) {
        this.userRepository = userRepository;
    }

    /** {@inheritDoc} */
    @Override
    public void checkEmail(User user) {
        
        if(userRepository.existsByEmail(user.getEmail())) {
            throw new UserEmailAlreadyExistsException(user.getEmail());
        }
    }
}