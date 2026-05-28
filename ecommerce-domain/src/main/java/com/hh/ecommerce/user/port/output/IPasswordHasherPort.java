package com.hh.ecommerce.user.port.output;

/**
 * Port de sortie pour le cryptage du passowrd.
 */
public interface IPasswordHasherPort {

    /**
     *  Cryptage du password.
     *  
     * @param password {@link String}.
     * @return {@link String}
     */
    String hash(String password);
}
