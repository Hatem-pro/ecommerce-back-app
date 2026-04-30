package com.hh.ecommerce.user.adapter;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.hh.ecommerce.user.dto.CartItemDto;
import com.hh.ecommerce.user.dto.UpdateUserCartRequestDto;
import com.hh.ecommerce.user.mapper.CartItemMapper;
import com.hh.ecommerce.user.port.input.IAddToCartPort;
import com.hh.ecommerce.user.port.input.IGetCartPort;
import com.hh.ecommerce.user.port.input.IRemoveFromCartPort;

import jakarta.validation.Valid;

@Component
public class CartWebAdapter {

    private IAddToCartPort addToCartPort;
    
    private IGetCartPort getCartPort;
    
    private IRemoveFromCartPort removeFromCartPort;
    
    private CartItemMapper cartItemMapper;
    
    public CartWebAdapter(IAddToCartPort addToCartPort,
            IGetCartPort getCartPort,
            IRemoveFromCartPort removeFromCartPort,
            CartItemMapper cartItemMapper) {
        
        this.addToCartPort = addToCartPort;
        this.getCartPort = getCartPort;
        this.removeFromCartPort = removeFromCartPort;
        this.cartItemMapper = cartItemMapper;
    }

    public List<CartItemDto> getCart(String email) {
        var cart = getCartPort.execute(email);
        return cartItemMapper.toDtos(cart.getItems());
    }

    public void addOrRemoveToCart(UUID productRef, @Valid UpdateUserCartRequestDto dataIn) {
        if(dataIn.quantity() >= 0) {
            addToCartPort.execute(dataIn.email(), productRef, dataIn.quantity());
        } else {
            removeFromCartPort.execute(dataIn.email(), productRef, Math.abs(dataIn.quantity()));
        }
        
    }
}
