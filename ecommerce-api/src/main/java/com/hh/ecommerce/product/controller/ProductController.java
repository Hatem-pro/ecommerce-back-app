package com.hh.ecommerce.product.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.hh.ecommerce.product.adapter.ProductWebAdapter;
import com.hh.ecommerce.product.dto.CreateProductRequestDto;
import com.hh.ecommerce.product.dto.ProductDto;
import com.hh.ecommerce.product.dto.UpdateQuantityRequestDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

/**
 * Controlleur de l'API Products.
 */
@RestController
@Tag(name = "Products", description = "API permmettant la gestion des produits")
@RequestMapping("/api/products")
public class ProductController {

    private ProductWebAdapter productWebAdapter;

    /**
     * Constructeur.
     * 
     * @param productWebAdapter : {@link ProductWebAdapter}
     */
    public ProductController(ProductWebAdapter productWebAdapter) {
        this.productWebAdapter = productWebAdapter;
    }
    
    @Operation(summary = "Récupérer le catalogue des produits")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Catalogue récupéré", content = @Content(
                array = @ArraySchema(schema = @Schema(implementation = ProductDto.class))))
    })
    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(productWebAdapter.get());
    }

    @Operation(summary = "Créer un produit")
    @ApiResponses(
            value = { 
            @ApiResponse(responseCode = "201", description = "Produit créé", content = @Content(
                    schema = @Schema(implementation = ProductDto.class))),
            @ApiResponse(responseCode = "400", description = "Données invalides", content = @Content(
                    schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "409", description = "Duplication d'une donnée devant être unique", content = @Content(
                    schema = @Schema(implementation = ProblemDetail.class))) })
    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@Valid @RequestBody CreateProductRequestDto productRequest) {
        
        var response = productWebAdapter.createProduct(productRequest);

        var location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{uuid}")
                .buildAndExpand(response.internalReference())
                .toUri();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .location(location)
                .body(response);
    }
    
    @Operation(summary = "Ajouter une quantité au stock d'un produit")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Stock augmenté"),
        @ApiResponse(responseCode = "400", description = "Données invalides", content = @Content(
                schema = @Schema(implementation = ProblemDetail.class))),
        @ApiResponse(responseCode = "404", description = "Produit introuvable", content = @Content(
                schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PatchMapping("/{internalReference}/increase-stock")
    public ResponseEntity<Void> increaseStock(
            @PathVariable UUID internalReference, 
            @Valid @RequestBody UpdateQuantityRequestDto updateQuantityRequest) {
        
        productWebAdapter.increaseStock(internalReference, updateQuantityRequest);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(summary = "Retirer une quantité au stock d'un produit")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Stock diminué"),
        @ApiResponse(responseCode = "400", description = "Données invalides", content = @Content(
                schema = @Schema(implementation = ProblemDetail.class))),
        @ApiResponse(responseCode = "404", description = "Produit introuvable", content = @Content(
                schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PatchMapping("/{internalReference}/decrease-stock")
    public ResponseEntity<Void> decreaseStock(
            @PathVariable UUID internalReference, 
            @Valid @RequestBody UpdateQuantityRequestDto updateQuantityRequest) {
        
        productWebAdapter.decreaseStock(internalReference, updateQuantityRequest);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(summary = "Supprimer un produit")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Produit supprimé"),
        @ApiResponse(responseCode = "404", description = "Produit introuvable", content = @Content(
                schema = @Schema(implementation = ProblemDetail.class)))
    })
    @DeleteMapping("/{internalReference}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID internalReference) {
        
        productWebAdapter.delete(internalReference);
        return ResponseEntity.noContent().build();
    }
}
