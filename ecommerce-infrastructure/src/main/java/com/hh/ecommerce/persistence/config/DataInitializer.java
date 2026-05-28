package com.hh.ecommerce.persistence.config;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.hh.ecommerce.persistence.product.entity.ProductEntity;
import com.hh.ecommerce.persistence.product.repository.JpaProductRepository;

/**
 * Remplissage de la bdd avec des données.
 */
@Configuration
public class DataInitializer {
    
    /**
     * Remplissage de la bdd avec des produits.
     * 
     * @param productRepository {@link JpaProductRepository}
     * @param encoder {@link PasswordEncoder}
     * @return {@link CommandLineRunner}
     */
    @Bean
    CommandLineRunner initDatabase(JpaProductRepository productRepository, PasswordEncoder encoder) {
        return args -> {
            
            // produits
            if (productRepository.count() == 0) {
                var p1 = ProductEntity.builder()
                        .category("Balai")
                        .code("code1")
                        .description("C'est un simple balai pour les moldus mais les sorciers l'aprécient particulierement "
                                + "pour son confort et sa vitesse lorsqu'ils volent dessus.")
                        .image("nimbus2026")
                        .internalReference(UUID.randomUUID())
                        .name("Super Nimbus 2026 Ultra")
                        .price(BigDecimal.valueOf(250))
                        .quantity(0)
                        .build();
                productRepository.save(p1);
                
                var p2 = ProductEntity.builder()
                        .category("Balai")
                        .code("code2")
                        .description("Ce n'est pas un simple balai. Avec celui-ci, aucune poussière ne resiste et celà dès le "
                                + "premier coup de balai. Votre sol restera propre pendant 1 semaine. C'est pour ça qu'on "
                                + "l'appelle le balaie futur.")
                        .image("balaieLeFuture")
                        .internalReference(UUID.randomUUID())
                        .name("Balaie le futur")
                        .price(BigDecimal.valueOf(125))
                        .quantity(7)
                        .build();
                productRepository.save(p2);
                
                var p3 = ProductEntity.builder()
                        .category("Balai")
                        .code("code3")
                        .description("Un simple balai. Remplit parfaitement son rôle de balai voilà tout.")
                        .image("balaiClassique")
                        .internalReference(UUID.randomUUID())
                        .name("Balai classique")
                        .price(BigDecimal.valueOf(25))
                        .quantity(70)
                        .build();
                productRepository.save(p3);
                
                var p4 = ProductEntity.builder()
                        .category("Balai")
                        .code("code4")
                        .description("C'est un simple balai pour les moldus mais les sorciers l'aprécient particulierement pour "
                                + "son confort et sa vitesse lorsqu'ils volent dessus.")
                        .image("nimbus2000")
                        .internalReference(UUID.randomUUID())
                        .name("Nimbus 2000")
                        .price(BigDecimal.valueOf(150))
                        .quantity(25)
                        .build();
                productRepository.save(p4);
                
                var p5 = ProductEntity.builder()
                        .category("Balai")
                        .code("code5")
                        .description("Ce n'est pas un simple balai. Avec celui-ci, aucune poussière ne resiste et celà dès le "
                                + "premier coup de balai. Votre sol restera propre pendant 1 semaine. C'est pour ça qu'on "
                                + "l'appelle le balaie futur.")
                        .image("balaieLeFuture")
                        .internalReference(UUID.randomUUID())
                        .name("Balaie le futur et même le passé")
                        .price(BigDecimal.valueOf(375))
                        .quantity(110)
                        .build();
                productRepository.save(p5);
                
                var p6 = ProductEntity.builder()
                        .category("Balai")
                        .code("code6")
                        .description("Un simple balai. Remplit parfaitement son rôle de balai voilà tout.")
                        .image("balaiClassique")
                        .internalReference(UUID.randomUUID())
                        .name("Balai classique un autre")
                        .price(BigDecimal.valueOf(25))
                        .quantity(70)
                        .build();
                productRepository.save(p6);
            }
        };
    }
}