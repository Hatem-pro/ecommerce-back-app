package com.hh.ecommerce.user.service;

import java.util.UUID;

import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;
import com.hh.ecommerce.user.exception.UserNotFoundException;
import com.hh.ecommerce.user.port.input.IRemoveFromCartPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

/**
 * Service d'application pour le cas d'utilisation : Retirer du panier de l'utilisateur.
 */
public class RemoveFromCart implements IRemoveFromCartPort {

    private final IUserRepositoryPort userRepository;
    
    private final IProductRepositoryPort productRepositoryPort;
    
    /**
     * Constructeur.
     * 
     * @param userRepository {@link IUserRepositoryPort}
     * @param productRepositoryPort {@link IProductRepositoryPort}
     */
    public RemoveFromCart(IUserRepositoryPort userRepository, IProductRepositoryPort productRepositoryPort) {
        this.userRepository = userRepository;
        this.productRepositoryPort = productRepositoryPort;
    }
    
    /** {@inheritDoc} */
    @Override
    public void execute(String email, UUID productInternalReference, int quantity) {

        if(!productRepositoryPort.existsByInternalReference(productInternalReference)) {
            throw new ProductNotFoundException(productInternalReference);
       }

       var optionalUser = userRepository.findByEmail(email);
       
       if(optionalUser.isEmpty()) {
           throw new UserNotFoundException(email);
       }
       
       optionalUser.get().removeProductFromUserCart(productInternalReference, quantity);
       userRepository.save(optionalUser.get());

    }
}
