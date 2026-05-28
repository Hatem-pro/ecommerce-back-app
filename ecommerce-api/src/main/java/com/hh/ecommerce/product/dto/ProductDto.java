package com.hh.ecommerce.product.dto;

import java.math.BigDecimal;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * Objet DTO pour la requête de création de produit.
 */
@Schema(name = "ProductDto", description = "Objet DTO pour la requête de création de produit.")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductDto(
        
        @Schema(description = "Référence interne du produit utilisé comme id")
        UUID internalReference,
        
        @Schema(description = "Nom du produit", example = "Baguette magique")
        @NotBlank(message = "Le nom est obligatoire")
        String name,
        
        @Schema(description = "Code du produit", example = "Produit1")
        @NotBlank(message = "Le code est obligatoire")
        String code,
        
        @Schema(description = "Catégorie de produit", example = "Sorcellerie")
        @NotBlank(message = "La catégorie est obligatoire")
        String category,
        
        @Schema(description = "Description du produit", example = "Outil principale chez les sorciers.")
        @NotBlank(message = "La description est obligatoire")
        String description,
        
        @Schema(description = "Prix du produit en euros", example = "50")
        @NotNull(message = "Le prix est obligatoire")
        @Positive(message = "Le prix doit être positif")
        BigDecimal price,
        
        @Schema(description = "Quantité disponible", example = "100")
        @NotNull(message = "La quantité est obligatoire")
        @PositiveOrZero(message = "La quantité doit être positive ou nulle")
        Integer quantity,
        
        @Schema(description = "Identifiant permettant de retrouver l'image", example = "baguette_magique")
        @NotBlank(message = "L'identifiant pour image est obligatoire")
        String image
        
        ) {

}
