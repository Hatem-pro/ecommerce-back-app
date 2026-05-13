package com.hh.ecommerce.user.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Objet DTO pour la creation d'un utilisateur.
 */
@Schema(name = "CreateUserRequestDto", description = "Objet DTO pour la creation d'un utilisateur.")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreateUserRequestDto(
        
        @Schema(description = "adresse mail de l'utilisateur", example = "user1@exemple.com")
        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Le champs email doit avoir le format d'une adresse email")
        String email,
        
        @Schema(description = "Nom d'utilisateur au sein de l'application", example = "User1")
        @NotBlank(message = "L'email est obligatoire")
        @Size(max = 40, message = "La taille du nom d'utilisateur ne peut contenir plus de 40 caracteres")
        String username,
        
        @Schema(description = "Mot de passe de l'utilisateur pour se connecter", example = "Azerty1234")
        @NotBlank(message = "Le password est obligatoire")
        String password) {
}
