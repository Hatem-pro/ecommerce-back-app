package com.hh.ecommerce.user.application;

import com.hh.ecommerce.user.model.CreateUserCommand;
import com.hh.ecommerce.user.model.User;
import com.hh.ecommerce.user.port.input.ICreateUserPort;
import com.hh.ecommerce.user.port.output.IPasswordHasherPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;
import com.hh.ecommerce.user.service.IUserChecker;

/**
 * Application du cas d'utilisation : Création d'un utilisateur
 */
public class CreateUser implements ICreateUserPort {

private final IUserRepositoryPort userRepository;
    
    private final IPasswordHasherPort passwordHasher;
    
    private final IUserChecker userChecker;
    
    public CreateUser(IUserRepositoryPort userRepository, IPasswordHasherPort passwordHasher, IUserChecker userChecker) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.userChecker = userChecker;
    }

    /** {@inheritDoc} */
    @Override
    public User execute(CreateUserCommand userCommand) {
        
        userChecker.checkEmail(userCommand.email());

        var user = User.createNew()
                .email(userCommand.email())
                .username(userCommand.username())
                .password(passwordHasher.hash(userCommand.password()))
                .build();
        
        userRepository.save(user);
        return user;
    }
}
