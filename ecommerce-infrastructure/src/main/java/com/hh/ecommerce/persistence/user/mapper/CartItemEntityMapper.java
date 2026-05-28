package com.hh.ecommerce.persistence.user.mapper;

import org.springframework.stereotype.Component;

import com.hh.ecommerce.persistence.user.entity.CartItemEntity;
import com.hh.ecommerce.user.model.CartItem;

/**
 * Mapper permettant la transformation de {@link CartItem} en {@link CartItemEntity} et inversement.
 */
@Component
public class CartItemEntityMapper {

    /**
     * Crée un model à partir de l'entity.
     * 
     * @param entity {@link CartItemEntity}
     * @return {@link CartItem}
     */
    public CartItem toModel(CartItemEntity entity) {
        if(entity == null) {
            return null;
        }
        
        return CartItem.builder()
                .productInternalReference(entity.getProductReference())
                .quantity(entity.getQuantity())
                .build();
    }

    /**
     * Crée une entity à partir du model.
     * 
     * @param model {@link CartItem}
     * @return {@link CartItemEntity}
     */
    public CartItemEntity toEntity(CartItem model) {
        
        var entity = new CartItemEntity();
        entity.setProductReference(model.getProductInternalReference());
        entity.setQuantity(model.getQuantity());
        
        return entity;
    }
}
