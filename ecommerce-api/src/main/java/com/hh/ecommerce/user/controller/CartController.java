package com.hh.ecommerce.user.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hh.ecommerce.user.adapter.CartWebAdapter;
import com.hh.ecommerce.user.dto.CartItemDto;
import com.hh.ecommerce.user.dto.UpdateUserCartRequestDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;

/**
 * Controlleur de l'API Cart.
 */
@RestController
@Tag(name = "Cart", description = "API permmettant la gestion des paniers")
@RequestMapping("/api/cart/items")
public class CartController {

private CartWebAdapter cartWebAdapter;
    
    public CartController(CartWebAdapter cartWebAdapter) {
        this.cartWebAdapter = cartWebAdapter;
    }
    
    @Operation(summary = "Récupérer le panier")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Panier récupéré", content = @Content(
                array = @ArraySchema(schema = @Schema(implementation = CartItemDto.class))))
    })
    @GetMapping
    public ResponseEntity<List<CartItemDto>> getCart(@RequestParam @Email String email) {
        var cart = cartWebAdapter.getCart(email);
        return ResponseEntity.ok(cart);
    }
    
    @Operation(summary = "Ajoute ou retire une quantité de produit du panier")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Panié modifié"),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable", content = @Content(
                    schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "400", description = "Quantité invalide", content = @Content(
                    schema = @Schema(implementation = ProblemDetail.class)))
        })
    @PatchMapping("/{productRef}")
    public ResponseEntity<Void> addOrRemoveToCart(
            @PathVariable UUID productRef, 
            @Valid @RequestBody UpdateUserCartRequestDto dataIn) {

        cartWebAdapter.addOrRemoveToCart(productRef, dataIn);
        return ResponseEntity.noContent().build(); 
    }
}
