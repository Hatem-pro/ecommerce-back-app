package com.hh.ecommerce.user.model;

public record CreateUserCommand(
        String username,
        String email,
        String password) {

}
