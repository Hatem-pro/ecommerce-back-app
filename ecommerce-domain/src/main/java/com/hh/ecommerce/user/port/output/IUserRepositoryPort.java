package com.hh.ecommerce.user.port.output;

import java.util.Optional;

import com.hh.ecommerce.user.model.User;

public interface IUserRepositoryPort {

    boolean existsByEmail(String email);
    
    Optional<User> findByEmail(String email);
    
    void save(User user);
}
