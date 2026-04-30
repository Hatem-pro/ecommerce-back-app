package com.hh.ecommerce.persistence.product.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hh.ecommerce.persistence.product.entity.ProductEntity;

public interface JpaProductRepository extends JpaRepository<ProductEntity, Long>  {

    void deleteByInternalReference(UUID internalReference);

    boolean existsByCode(String code);

    boolean existsByInternalReference(UUID internalReference);

    boolean existsByName(String name);

    Optional<ProductEntity> findByInternalReference(UUID internalReference);
}
