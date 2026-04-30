package com.hh.ecommerce.persistence.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hh.ecommerce.persistence.user.entity.UserEntity;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long>{

    boolean existsByEmail(String email);
    
    Optional<UserEntity> findByEmail(String email);
    
}
