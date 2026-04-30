package com.hh.ecommerce.security.encryption;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.hh.ecommerce.user.port.output.IPasswordHasherPort;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class BCryptPasswordAdapter implements IPasswordHasherPort {

    private final BCryptPasswordEncoder bCrypt;
    
    @Override
    public String hash(String password) {
        return bCrypt.encode(password);
    }
}
