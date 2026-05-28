package com.hh.ecommerce.persistence.user.mapper;

import org.springframework.stereotype.Component;

import com.hh.ecommerce.persistence.user.entity.UserEntity;
import com.hh.ecommerce.user.model.User;

import lombok.RequiredArgsConstructor;

/**
 * Mapper permettant la transformation de {@link User} en {@link UserEntity} et inversement.
 */
@RequiredArgsConstructor
@Component
public class UserEntityMapper {

    private final CartEntityMapper cartMapper;

    /**
     * Crée un model à partir de l'entity.
     * 
     * @param entity {@link UserEntity}
     * @return {@link User}
     */
    public User toModel(UserEntity entity) {

        if(entity == null) {
            return null;
        }
        return User.fromPersistence(entity.getInternalReference(), entity.getVersion(), cartMapper.toModel(entity.getCart()))
                .email(entity.getEmail())
                .username(entity.getUsername())
                .password(entity.getPassword())
                .build();
    }
    
    /**
     * Crée une entity à partir du model.
     * 
     * @param model {@link User}
     * @return {@link UserEntity}
     */
    public UserEntity toEntity(User model) {
        
        var entity = new UserEntity();
        entity.setEmail(model.getEmail());
        entity.setInternalReference(model.getInternalReference());
        entity.setUsername(model.getUsername());
        entity.setPassword(model.getPassword());
        entity.setVersion(model.getVersion());
        entity.setCart(cartMapper.toEntity(model.getCart()));
        return entity;
    }
    
    /**
     * Mets à jour l'entity avec les données du model.
     * 
     * @param entity {@link UserEntity}
     * @param model {@link User}
     */
    public void updateUserEntity(UserEntity entity, User model) {
        
        entity.setEmail(model.getEmail());
        entity.setInternalReference(model.getInternalReference());
        entity.setUsername(model.getUsername());
        entity.setPassword(model.getPassword());
        entity.setVersion(model.getVersion());
        
        cartMapper.updateCartEntity(entity.getCart(), model.getCart());
    }
}
