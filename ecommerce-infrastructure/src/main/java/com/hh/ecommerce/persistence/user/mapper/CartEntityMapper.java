package com.hh.ecommerce.persistence.user.mapper;

import java.util.ArrayList;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.hh.ecommerce.persistence.user.entity.CartEntity;
import com.hh.ecommerce.user.model.Cart;
import com.hh.ecommerce.user.model.CartItem;

import lombok.RequiredArgsConstructor;

/**
 * Mapper permettant la transformation de {@link Cart} en {@link CartEntity} et inversement.
 */
@RequiredArgsConstructor
@Component
public class CartEntityMapper {

    private final CartItemEntityMapper cartItemMapper;
    
    /**
     * Crée un model à partir de l'entity.
     * 
     * @param entity {@link CartEntity}
     * @return {@link Cart}
     */
    public Cart toModel(CartEntity entity) {
        
        if(entity == null) {
            return null;
        }
        
        return Cart.builder()
                .items(entity.getItems() == null ? new ArrayList<CartItem>() : entity.getItems()
                        .stream()
                        .map(itemEntity -> cartItemMapper.toModel(itemEntity))
                        .collect(Collectors.toCollection(ArrayList<CartItem>::new)))
                .build();
    }
    
    /**
     * Crée une entity à partir du model.
     * 
     * @param model {@link Cart}
     * @return {@link CartEntity}
     */
    public CartEntity toEntity(Cart model) {
        
        var entity = new CartEntity();
        entity.setItems(model.getItems()
                .stream()
                .map(modelItem -> cartItemMapper.toEntity(modelItem))
                .toList());
        
        return entity;
    }

    /**
     * Mets à jour l'entity avec les données du model.
     * 
     * @param entity {@link CartEntity}
     * @param model {@link Cart}
     */
    public void updateCartEntity(CartEntity entity, Cart model) {

        // On retire les element qui ne sont plus dans le panier
        entity.getItems().removeIf(
                itemEntity -> !model.getItems()
                    .stream()
                    .map(modelItem -> modelItem.getProductInternalReference())
                    .toList()
                    .contains(itemEntity.getProductReference()));
        
        for(CartItem itemModel : model.getItems()) {
            
            var optionaItemEntity = entity.getItems()
                    .stream()
                    .filter(itemEntity -> itemModel.getProductInternalReference().equals(itemEntity.getProductReference()))
                    .findFirst();
            
            if(optionaItemEntity.isEmpty()) {
                // C'est un nouveau produit à ajouter au panier
                var newItemEntity = cartItemMapper.toEntity(itemModel);
                entity.getItems().add(newItemEntity);
                newItemEntity.setCart(entity);
            
            } else {
                // C'est un produit à mettre à jour
                optionaItemEntity.get().setQuantity(itemModel.getQuantity());
            }
        }
    }
}
