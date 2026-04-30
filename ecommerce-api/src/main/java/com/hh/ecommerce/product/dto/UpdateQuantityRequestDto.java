package com.hh.ecommerce.product.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(name = "UpdateQuantityRequestDto", description = "Objet DTO pour un produit")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UpdateQuantityRequestDto(
        
        @Schema(description = "Variation de quantité (+ ou -)", example = "2")
        @NotNull(message = "La quantité est obligatoire")
        @Min(value = 0, message = "Le delta doit être positif")
        Integer delta) {

}
