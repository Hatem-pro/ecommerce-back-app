package com.hh.ecommerce.user.port.output;

public interface IPasswordHasherPort {

    String hash(String password);
}
