package com.hh.ecommerce.user.application;

import java.util.UUID;

import com.hh.ecommerce.common.exception.ProductNotFoundException;
import com.hh.ecommerce.product.port.output.IProductRepositoryPort;
import com.hh.ecommerce.user.exception.UserNotFoundException;
import com.hh.ecommerce.user.port.input.IRemoveFromCartPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

public class RemoveFromCart implements IRemoveFromCartPort {


    private final IUserRepositoryPort userRepository;
    
    private final IProductRepositoryPort productRepositoryPort;
    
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
