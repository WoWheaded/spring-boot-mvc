package org.example.springbootmvc.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.springbootmvc.model.User;
import org.example.springbootmvc.model.dto.UserDto;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserService userService;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldSuccessCreateUser() throws Exception {
        UserDto userDto = new UserDto(null, "test_name", "test@mail.com", 25, List.of());
        String userJson = objectMapper.writeValueAsString(userDto);

        var userJsonResponse = mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        var userDtoResponse = objectMapper.readValue(userJsonResponse, UserDto.class);
        assertEquals(userDto.name(), userDtoResponse.name());
        assertEquals(userDto.email(), userDtoResponse.email());
        assertEquals(userDto.age(), userDtoResponse.age());
        assertEquals(userDto.pets(), userDtoResponse.pets());
    }

    @Test
    void shouldSuccessSearchUserById() throws Exception {
        var user = new User(
                null,
                "test_name",
                "test@mail.com",
                25,
                List.of()
        );
        user = userService.createUser(user);
        String foundUserJson = mockMvc.perform(get("/users/{userId}", 1L))
                .andExpect(status().is(200))
                .andReturn()
                .getResponse()
                .getContentAsString();
        User foundUser = objectMapper.readValue(foundUserJson, User.class);

        assertThat(user)
                .usingRecursiveComparison()
                .isEqualTo(foundUser);
    }

    @Test
    void shouldReturnNotFoundWhenUserNotPresented() throws Exception {
        mockMvc.perform(get("/users/{id}", Integer.MIN_VALUE))
                .andExpect(status().is(404));
    }
}