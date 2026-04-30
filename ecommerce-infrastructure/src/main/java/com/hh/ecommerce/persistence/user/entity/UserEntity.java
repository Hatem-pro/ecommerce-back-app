package com.hh.ecommerce.persistence.user.entity;

import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false, updatable = false)
    private UUID internalReference;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password;
    
    @Version
    @Column(nullable = false)
    private Long version;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private CartEntity cart;
    
    public void setCart(CartEntity cart) {
        this.cart = cart;
        if (cart != null) {
            cart.setUser(this);
        }
    }
}
