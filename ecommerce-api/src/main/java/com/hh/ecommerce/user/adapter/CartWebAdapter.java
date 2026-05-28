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

/**
 * Adapteur permettant la liaison entre la couche API et la couche APPLICATION pour les cas
 * d'utilisations liés aux 'Carts'.
 */
@Component
public class CartWebAdapter {

    private IAddToCartPort addToCartPort;
    
    private IGetCartPort getCartPort;
    
    private IRemoveFromCartPort removeFromCartPort;
    
    private CartItemMapper cartItemMapper;
    
    /**
     * Constructeur.
     * 
     * @param addToCartPort {@link IAddToCartPort}
     * @param getCartPort {@link IGetCartPort}
     * @param removeFromCartPort {@link IRemoveFromCartPort}
     * @param cartItemMapper {@link CartItemMapper}
     */
    public CartWebAdapter(IAddToCartPort addToCartPort,
            IGetCartPort getCartPort,
            IRemoveFromCartPort removeFromCartPort,
            CartItemMapper cartItemMapper) {
        
        this.addToCartPort = addToCartPort;
        this.getCartPort = getCartPort;
        this.removeFromCartPort = removeFromCartPort;
        this.cartItemMapper = cartItemMapper;
    }

    /**
     * Adapteur pour le cas d'utilisation : Récuperation du panier via 'email'.
     * 
     * @param email {@link String}
     * @return Liste de {@link CartItemDto}
     */
    public List<CartItemDto> getCart(String email) {
        var cart = getCartPort.execute(email);
        return cartItemMapper.toDtos(cart.getItems());
    }

    /**
     * Adapteur pour le cas d'utilisation : Ajouter ou retirer une quantité d'un produit.
     * 
     * @param productRef {@link UUID}
     * @param dataIn {@link UpdateUserCartRequestDto}
     */
    public void addOrRemoveToCart(UUID productRef, @Valid UpdateUserCartRequestDto dataIn) {
        if(dataIn.quantity() >= 0) {
            addToCartPort.execute(dataIn.email(), productRef, dataIn.quantity());
        } else {
            removeFromCartPort.execute(dataIn.email(), productRef, Math.abs(dataIn.quantity()));
        }
    }
}
