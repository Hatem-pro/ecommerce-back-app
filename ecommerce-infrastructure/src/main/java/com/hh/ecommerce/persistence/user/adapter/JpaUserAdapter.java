package com.hh.ecommerce.persistence.user.adapter;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.hh.ecommerce.persistence.user.mapper.UserEntityMapper;
import com.hh.ecommerce.persistence.user.repository.JpaUserRepository;
import com.hh.ecommerce.user.model.User;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

/**
 * Adpateur qui implémente {@link IUserRepositoryPort}.
 */
@RequiredArgsConstructor
@Component
@Transactional
public class JpaUserAdapter implements IUserRepositoryPort {
    
    private final JpaUserRepository userRepository;
    
    private final UserEntityMapper userMapper;
    
    /** {@inheritDoc} */
    @Override
    public boolean existsByEmail(String email) {
        
        return userRepository.existsByEmail(email);
    }

    /** {@inheritDoc} */
    @Override
    public Optional<User> findByEmail(String email) {
        
        var optionalUserEntity = userRepository.findByEmail(email);
        return optionalUserEntity.isPresent() ? Optional.of(userMapper.toModel(optionalUserEntity.get())) : Optional.empty();
    }

    /** {@inheritDoc} */
    @Override
    public void save(User user) {
        
        var optionalUserEntity = userRepository.findByEmail(user.getEmail());
        
        if(optionalUserEntity.isPresent()) {
            userMapper.updateUserEntity(optionalUserEntity.get(), user);
            userRepository.save(optionalUserEntity.get());
        } else {
            var userEntity = userMapper.toEntity(user);
            userRepository.save(userEntity);
        }
    }
}
