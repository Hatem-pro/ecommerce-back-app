package com.hh.ecommerce.product.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * Objet DTO pour un produit.
 */
@Schema(name = "UpdateQuantityRequestDto", description = "Objet DTO pour un produit.")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UpdateQuantityRequestDto(
        
        @Schema(description = "Variation de quantité (+ ou -)", example = "2")
        @NotNull(message = "La quantité est obligatoire")
        @PositiveOrZero(message = "Le delta doit être positif")
        Integer delta) {

}
