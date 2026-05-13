package com.hh.ecommerce.user.dto;

import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.hh.ecommerce.user.model.CartItem;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Objet DTO pour un utilisateur.
 */
@Schema(name = "UserDto", description = "Objet DTO pour un utilisateur.")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserDto(
        
        @Schema(description = "Référence interne du user utilisé comme id")
        UUID internalReference,
        
        @Schema(description = "Email de l'utilisateur", example = "toto@exemple.com")
        @Email(message = "Format email")
        @NotBlank(message = "L'email est obligatoire")
        String email,
        
        @Schema(description = "Username de l'utilisateur", example = "Username")
        @NotBlank(message = "La username est obligatoire")
        String username,
        
        @Schema(description = "Password de l'utilisateur", example = "Azerty123")
        @NotBlank(message = "La password est obligatoire")
        String password,
        
        @Schema(description = "Panier de l'utilisateur")
        List<CartItem> cart) {

}
