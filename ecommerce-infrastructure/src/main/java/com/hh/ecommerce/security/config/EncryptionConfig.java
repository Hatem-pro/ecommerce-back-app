package com.hh.ecommerce.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Configuration des beans pour le service de cryptage.
 */
@Configuration
public class EncryptionConfig {

    /**
     * Initialisation du bean {@link BCryptPasswordEncoder}.
     * 
     * @return {@link BCryptPasswordEncoder}
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
