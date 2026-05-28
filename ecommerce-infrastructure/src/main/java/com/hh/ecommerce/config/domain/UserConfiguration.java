package com.hh.ecommerce.config.domain;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hh.ecommerce.product.port.output.IProductRepositoryPort;
import com.hh.ecommerce.user.port.input.IAddToCartPort;
import com.hh.ecommerce.user.port.input.ICreateUserPort;
import com.hh.ecommerce.user.port.input.IGetCartPort;
import com.hh.ecommerce.user.port.input.IRemoveFromCartPort;
import com.hh.ecommerce.user.port.output.IPasswordHasherPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;
import com.hh.ecommerce.user.service.AddToCart;
import com.hh.ecommerce.user.service.CreateUser;
import com.hh.ecommerce.user.service.GetCart;
import com.hh.ecommerce.user.service.IUserChecker;
import com.hh.ecommerce.user.service.RemoveFromCart;
import com.hh.ecommerce.user.service.UserChecker;

/**
 * Configuration des beans pour le domain 'User'.
 */
@Configuration
public class UserConfiguration {

    /**
     * Initialisation du bean {@link IAddToCartPort}.
     * 
     * @param productRepositoryPort {@link IProductRepositoryPort}
     * @return {@link IAddToCartPort}
     */
    @Bean
    public IAddToCartPort addToCart(IUserRepositoryPort userRepositoryPort, IProductRepositoryPort productRepositoryPort) {
        return new AddToCart(userRepositoryPort, productRepositoryPort);
    }
    
    /**
     * Initialisation du bean {@link IUserChecker}.
     * 
     * @param userRepositoryPort {@link IUserRepositoryPort}
     * @return {@link IUserChecker}
     */
    @Bean
    public IUserChecker userChecker(IUserRepositoryPort userRepositoryPort) {
        return new UserChecker(userRepositoryPort);
    }
    
    /**
     * Initialisation du bean {@link ICreateUserPort}.
     * 
     * @param userRepositoryPort {@link IUserRepositoryPort}
     * @param passwordHasherPort {@link IPasswordHasherPort}
     * @param userChecker {@link IUserChecker}
     * @return {@link ICreateUserPort}
     */
    @Bean
    public ICreateUserPort createUser(
            IUserRepositoryPort userRepositoryPort, 
            IPasswordHasherPort passwordHasherPort, 
            IUserChecker userChecker) {
        
        return new CreateUser(userRepositoryPort, passwordHasherPort, userChecker);
    }
    
    /**
     * Initialisation du bean {@link IGetCartPort}.
     * 
     * @param userRepositoryPort {@link IUserRepositoryPort}
     * @return {@link IGetCartPort}
     */
    @Bean
    public IGetCartPort getCart(IUserRepositoryPort userRepositoryPort) {
        return new GetCart(userRepositoryPort);
    }
    
    /**
     * Initialisation du bean {@link IRemoveFromCartPort}.
     * 
     * @param userRepositoryPort {@link IUserRepositoryPort}
     * @param productRepositoryPort {@link IProductRepositoryPort}
     * @return {@link IRemoveFromCartPort}
     */
    @Bean
    public IRemoveFromCartPort removeFromCart(
            IUserRepositoryPort userRepositoryPort, 
            IProductRepositoryPort productRepositoryPort) {
        
        return new RemoveFromCart(userRepositoryPort, productRepositoryPort);
    }
}
