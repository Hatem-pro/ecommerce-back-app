package com.hh.ecommerce.user.application;

import com.hh.ecommerce.user.exception.UserNotFoundException;
import com.hh.ecommerce.user.model.Cart;
import com.hh.ecommerce.user.port.input.IGetCartPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

public class GetCart implements IGetCartPort {

    private final IUserRepositoryPort userRepository;
    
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
