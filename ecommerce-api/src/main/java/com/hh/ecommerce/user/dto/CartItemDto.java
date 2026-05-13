package com.hh.ecommerce.user.dto;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Positive;

/**
 * Objet DTO pour un élément du panier.
 */
@Schema(name = "CartItemDto", description = "Objet DTO pour un élément du panier")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CartItemDto(
        
        @Schema(description = "Référence interne du produit")
        UUID productInternalReference,
        
        @Schema(description = "Quantité présente dans le panier", example = "4")
        @Positive(message = "La quantité doit être positif")
        Integer quantity) {

}
