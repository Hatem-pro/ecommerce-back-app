package com.hh.ecommerce.user.service;

import com.hh.ecommerce.user.exception.UserNotFoundException;
import com.hh.ecommerce.user.model.Cart;
import com.hh.ecommerce.user.port.input.IGetCartPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

/**
 * Service d'application pour le cas d'utilisation : Récupération du panier de l'utilisateur.
 */
public class GetCart implements IGetCartPort {

    private final IUserRepositoryPort userRepository;
    
    /**
     * Constructeur.
     * 
     * @param userRepository {@link IUserRepositoryPort}
     */
    public GetCart(IUserRepositoryPort userRepository) {
        this.userRepository = userRepository;
    }
    
    /** {@inheritDoc} */
    @Override
    public Cart execute(String email) {

        var optionalUser = userRepository.findByEmail(email);
        
        if(optionalUser.isEmpty()) {
            throw new UserNotFoundException(email);
        }
        
        return optionalUser.get().getCart();
    }
}
