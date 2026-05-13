package com.hh.ecommerce.user.controller;


import java.util.stream.Stream;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.hh.ecommerce.user.adapter.UserWebAdapter;
import com.hh.ecommerce.user.exception.UserEmailAlreadyExistsException;
import com.hh.ecommerce.user.mapper.CreateUserRequestMapperImpl;
import com.hh.ecommerce.user.mapper.UserDtoMapperImpl;
import com.hh.ecommerce.user.model.CreateUserCommand;
import com.hh.ecommerce.user.model.User;
import com.hh.ecommerce.user.port.input.ICreateUserPort;

@WebMvcTest(UserController.class)
@Import({UserWebAdapter.class, UserDtoMapperImpl.class, CreateUserRequestMapperImpl.class})
public class CreateUserIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private ICreateUserPort createUserPort;
    
    @DisplayName("Quand on crée un user, alors la sauvegarde du user est lancée et le code 201 est renvoyé.")
    @Test
    void shouldReturn201() throws Exception {
        
        // GIVEN
        var username = "username";
        var password = "Azerty123";
        var email = "toto@exemple.com";
        var json = "{ \"username\": \"%s\", \"email\": \"%s\", \"password\": \"%s\" }".formatted(username, email, password);
        
        var command = new CreateUserCommand(username, email, password);
        
        var savedUser = User.createNew()
                .username(username)
                .email(email)
                .password(password)
                .build();
        
        // stub
        Mockito.when(createUserPort.execute(ArgumentMatchers.any())).thenReturn(savedUser);

        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers
                        .header()
                        .string("Location", Matchers.containsString("/api/users/%s".formatted(savedUser.getInternalReference().toString()))))
                .andExpect(MockMvcResultMatchers.jsonPath("$.username", Matchers.is(username)))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email", Matchers.is(email)));

        // On vérifie que l'API a bien appelé le domaine
        Mockito.verify(createUserPort).execute(command);
    }
    
    @DisplayName("Quand on tente de créer un user avec un champs devant avoir une valeur unique et déjà existante, "
            + "alors la sauvegarde du produit échoue et le code 409 est renvoyé.")
    @Test
    void shouldReturn409() throws Exception {
        
        // GIVEN
        var username = "username";
        var password = "Azerty123";
        var email = "toto@exemple.com";
        var json = "{ \"username\": \"%s\", \"email\": \"%s\", \"password\": \"%s\" }".formatted(username, email, password);
        
        // stub
        Mockito.when(createUserPort.execute(ArgumentMatchers.any())).thenThrow(new UserEmailAlreadyExistsException(email));

        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isConflict());
    }
    
    @DisplayName("Quand on tente de créer un user avec des données en entrée invalides, alors le code 400 est renvoyé directement.")
    @ParameterizedTest
    @MethodSource("provideExceptionsFor400")
    void shouldReturn400BeforeCallDomain(String json) throws Exception {
        
        // GIVEN
        
        // WHEN THEN
        mockMvc.perform(MockMvcRequestBuilders.post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
        
        Mockito.verify(createUserPort, Mockito.never()).execute(ArgumentMatchers.any());
    }
    
    private static Stream<String> provideExceptionsFor400() {
        return Stream.of(
                "{ \"username\": \"\", \"email\": \"toto@exemple.com\", \"password\": \"Azerty123\" }",
                "{ \"username\": \"username\", \"email\": \"\", \"password\": \"Azerty123\" }",
                "{ \"username\": \"username\", \"email\": \"toto@exemple.com\", \"password\": \"\" }");
    }

}
