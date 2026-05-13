package com.hh.ecommerce.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.hh.ecommerce.user.adapter.UserWebAdapter;
import com.hh.ecommerce.user.dto.CreateUserRequestDto;
import com.hh.ecommerce.user.dto.UserDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

/**
 * Controlleur de l'API Users.
 */
@RestController
@Tag(name = "Users", description = "API permmettant la gestion des utilisateurs")
@RequestMapping("/api/users")
public class UserController {

    private UserWebAdapter userWebAdapter;
    
    public UserController(UserWebAdapter userWebAdapter) {
        this.userWebAdapter = userWebAdapter;
    }
    
    @Operation(summary = "Créer un user")
    @ApiResponses(value = { 
            @ApiResponse(responseCode = "201", description = "User créé", content = @Content(
                    schema = @Schema(implementation = UserDto.class))),
            @ApiResponse(responseCode = "400", description = "Données invalides", content = @Content(
                    schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "Duplication d'une donnée devant être unique", content = @Content(
                    schema = @Schema(implementation = ProblemDetail.class))) })
    @PostMapping
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody CreateUserRequestDto userRequest) {
        
        var response = userWebAdapter.createUser(userRequest);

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
    
}
