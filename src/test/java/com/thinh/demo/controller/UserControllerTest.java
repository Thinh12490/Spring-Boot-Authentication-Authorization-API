package com.thinh.demo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.thinh.demo.dto.request.UserCreationRequest;
import com.thinh.demo.dto.response.UserResponse;
import com.thinh.demo.service.UserService;
import lombok.experimental.FieldDefaults;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.LocalDate;

import static org.hamcrest.Matchers.hasItem;

//@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(UserController.class)
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
class UserControllerTest {
    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    UserService userService;

    UserCreationRequest userCreationRequest;
    UserResponse userResponse;

    @BeforeEach
    void setUp() {
        LocalDate birthDate = LocalDate.of(1995, 5, 15);

        userCreationRequest = new UserCreationRequest();
        userCreationRequest.setUsername("testuser");
        userCreationRequest.setPassword("Test@1234");
        userCreationRequest.setFirstName("Test");
        userCreationRequest.setLastName("User");
        userCreationRequest.setBirthday(birthDate);

        userResponse = new UserResponse();
        userResponse.setId(1);
        userResponse.setUsername("testuser");
        userResponse.setFirstName("Test");
        userResponse.setLastName("User");
        userResponse.setBirthday(birthDate);
    }

    @Test
    void createUser_validRequest_success() throws Exception {
        // GIVEN
        String requestJson = objectMapper.writeValueAsString(userCreationRequest);

        Mockito.when(userService.createUser(ArgumentMatchers.any())).thenReturn(userResponse);

        // WHEN, THEN
        mockMvc.perform(MockMvcRequestBuilders
                .post("/users")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(requestJson))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("code")
                        .value(1000))
                .andExpect(MockMvcResultMatchers.jsonPath("result.id")
                        .value(1)
        );
    }

    @Test
    void createUser_invalidUsername_fail() throws Exception {
        // GIVEN
        userCreationRequest.setUsername("ab"); // Invalid username (too short)
        String requestJson = objectMapper.writeValueAsString(userCreationRequest);

        // WHEN, THEN
        mockMvc.perform(MockMvcRequestBuilders
                .post("/users")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(requestJson))
                .andExpect(MockMvcResultMatchers.status().isBadRequest())
                .andExpect(MockMvcResultMatchers.jsonPath("$[*].code",
                        hasItem(1003)))
                .andExpect(MockMvcResultMatchers.jsonPath("$[*].message",
                        hasItem("username: Username must be at least 3 characters"))
        );
    }

}
