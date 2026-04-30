package com.hh.ecommerce.config.domain;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hh.ecommerce.product.port.output.IProductRepositoryPort;
import com.hh.ecommerce.user.application.AddToCart;
import com.hh.ecommerce.user.application.CreateUser;
import com.hh.ecommerce.user.application.GetCart;
import com.hh.ecommerce.user.application.RemoveFromCart;
import com.hh.ecommerce.user.port.input.IAddToCartPort;
import com.hh.ecommerce.user.port.input.ICreateUserPort;
import com.hh.ecommerce.user.port.input.IGetCartPort;
import com.hh.ecommerce.user.port.input.IRemoveFromCartPort;
import com.hh.ecommerce.user.port.output.IPasswordHasherPort;
import com.hh.ecommerce.user.port.output.IUserRepositoryPort;
import com.hh.ecommerce.user.service.IUserChecker;
import com.hh.ecommerce.user.service.UserChecker;


@Configuration
public class UserConfiguration {

    @Bean
    public IAddToCartPort addToCart(IUserRepositoryPort userRepositoryPort, IProductRepositoryPort productRepositoryPort) {
        return new AddToCart(userRepositoryPort, productRepositoryPort);
    }
    
    @Bean
    public IUserChecker userChecker(IUserRepositoryPort userRepositoryPort) {
        return new UserChecker(userRepositoryPort);
    }
    
    @Bean
    public ICreateUserPort createUser(IUserRepositoryPort userRepositoryPort, IPasswordHasherPort passwordHasherPort, IUserChecker userChecker) {
        return new CreateUser(userRepositoryPort, passwordHasherPort, userChecker);
    }
    
    @Bean
    public IGetCartPort getCart(IUserRepositoryPort userRepositoryPort) {
        return new GetCart(userRepositoryPort);
    }
    
    @Bean
    public IRemoveFromCartPort removeFromCart(IUserRepositoryPort userRepositoryPort, IProductRepositoryPort productRepositoryPort) {
        return new RemoveFromCart(userRepositoryPort, productRepositoryPort);
    }
}
