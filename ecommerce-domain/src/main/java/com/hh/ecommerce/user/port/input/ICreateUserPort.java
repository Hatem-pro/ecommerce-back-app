package com.hh.ecommerce.user.port.input;

import com.hh.ecommerce.user.model.CreateUserCommand;
import com.hh.ecommerce.user.model.User;

/**
 * Port d'entrée du cas d'utilisation : Création d'un untilisateur.
 */
public interface ICreateUserPort {

    /**
     * Permet la creation de l'utilisateur, le password est encodé avant d'etre stocké.
     * 
     * @param userCommand {@link CreateUserCommand}
     * @return {@link User}
     */
    User execute(CreateUserCommand userCommand);
}
 