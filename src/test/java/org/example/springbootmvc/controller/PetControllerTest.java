package org.example.springbootmvc.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.springbootmvc.model.Pet;
import org.example.springbootmvc.model.dto.PetDTO;
import org.example.springbootmvc.model.User;
import org.example.springbootmvc.service.PetService;
import org.example.springbootmvc.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PetService petService;

    @Autowired
    private UserService userService;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldSuccessCreatePet() throws Exception {
        var user = new User(
                null,
                "test_name",
                "test@mail.com",
                25,
                List.of()
        );
        user = userService.createUser(user);

        PetDTO petDto = new PetDTO(null, "test_name", user.id());
        String petJson = objectMapper.writeValueAsString(petDto);

        var petJsonResponse = mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(petJson))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        var petDtoResponse = objectMapper.readValue(petJsonResponse, PetDTO.class);
        assertEquals(petDto.name(), petDtoResponse.name());
        assertEquals(petDto.userId(), petDtoResponse.userId());
        assertNotNull(petDtoResponse.id());
    }

    @Test
    void shouldSuccessSearchPetById() throws Exception {
        var user = new User(
                null,
                "test_name",
                "test@mail.com",
                25,
                List.of()
        );
        user = userService.createUser(user);
        var pet = new Pet(
                null,
                "test_name",
                1L
        );
        pet = petService.createPet(pet);

        String foundPetJson = mockMvc.perform(get("/pets/{petId}", user.id()))
                .andExpect(status().is(200))
                .andReturn()
                .getResponse()
                .getContentAsString();
        Pet foundPet = objectMapper.readValue(foundPetJson, Pet.class);

        assertThat(pet)
                .usingRecursiveComparison()
                .isEqualTo(foundPet);
    }

    @Test
    void shouldReturnNotFoundWhenPetNotPresented() throws Exception {
        mockMvc.perform(get("/pets/{petId}", Integer.MIN_VALUE))
                .andExpect(status().is(404));
    }
}