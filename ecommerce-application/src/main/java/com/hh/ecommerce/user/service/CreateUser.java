package com.hh.ecommerce.user.service;

import com.hh.ecommerce.user.model.CreateUserCommand;
import com.hh.ecommerce.user.model.User;
import com.hh.ecommerce.user.port.input.ICreateUserPort;
import com.hh.ecommerce.user.port.output.IPasswordHasherPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

/**
 * Service d'application pour le cas d'utilisation : Création d'un utilisateur.
 */
public class CreateUser implements ICreateUserPort {

private final IUserRepositoryPort userRepository;
    
    private final IPasswordHasherPort passwordHasher;
    
    private final IUserChecker userChecker;
    
    /**
     * Constructeur.
     * 
     * @param userRepository {@link IUserRepositoryPort}
     * @param passwordHasher {@link IPasswordHasherPort}
     * @param userChecker {@link IUserChecker}
     */
    public CreateUser(IUserRepositoryPort userRepository, IPasswordHasherPort passwordHasher, IUserChecker userChecker) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.userChecker = userChecker;
    }

    /** {@inheritDoc} */
    @Override
    public User execute(CreateUserCommand userCommand) {

        var user = User.createNew()
                .email(userCommand.email())
                .username(userCommand.username())
                .password(passwordHasher.hash(userCommand.password()))
                .build();
        
        userChecker.checkEmail(user);
        
        userRepository.save(user);
        return user;
    }
}
