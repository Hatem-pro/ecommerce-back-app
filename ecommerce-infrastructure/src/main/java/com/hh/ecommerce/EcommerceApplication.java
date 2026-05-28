package com.hh.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Initialise l'application et configure l'injection de dépendances globale.
 */
@SpringBootApplication
public class EcommerceApplication {
    
    /**
     * Point d'entrée de l'application.
     */
    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
    }

}
