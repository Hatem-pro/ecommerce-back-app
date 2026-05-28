package com.hh.ecommerce.user.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Objet DTO pour ajouter ou retirer des produits du panier.
 */
@Schema(name = "UpdateUserCartRequestDto", description = "Objet DTO pour ajouter ou retirer des produits du panier.")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UpdateUserCartRequestDto(
        
        @Schema(description = "Email de l'utilisateur", example = "toto@exemple.com")
        @Email(message = "Format email")
        @NotBlank(message = "L'email est obligatoire")
        String email,
        
        @Schema(description = "Quantité", example = "2")
        @NotNull(message = "La quantité est obligatoire")
        Integer quantity) {

}
