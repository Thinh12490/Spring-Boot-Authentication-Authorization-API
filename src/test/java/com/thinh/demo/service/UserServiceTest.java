package com.thinh.demo.service;

import com.thinh.demo.dto.request.UserCreationRequest;
import com.thinh.demo.dto.response.UserResponse;
import com.thinh.demo.entity.User;
import com.thinh.demo.exception.AppException;
import com.thinh.demo.repository.UserRepository;
import lombok.experimental.FieldDefaults;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
class UserServiceTest {
    @Autowired
    UserService userService;
    @MockitoBean
    UserRepository userRepository;

    UserCreationRequest userCreationRequest;
    UserResponse userResponse;
    User user;
    final LocalDate birthDate = LocalDate.of(1995, 5, 15);

    @BeforeEach
    void setUp() {
        userCreationRequest = new UserCreationRequest();
        userCreationRequest.setUsername("tester");
        userCreationRequest.setPassword("Test@1234");
        userCreationRequest.setFirstName("Test");
        userCreationRequest.setLastName("User");
        userCreationRequest.setBirthday(birthDate);

        userResponse = new UserResponse();
        userResponse.setId(1);
        userResponse.setUsername("tester");
        userResponse.setFirstName("Test");
        userResponse.setLastName("User");
        userResponse.setBirthday(birthDate);

        user = new User();
        user.setId(1);
        user.setUsername("tester");
        user.setFirstName("Test");
        user.setLastName("User");
        user.setBirthday(birthDate);
    }

    @Test
    void createUser_validRequest_success() {
        // GIVEN
        when(userRepository.existsByUsername(anyString()))
                .thenReturn(false);
        when(userRepository.save(any()))
                .thenReturn(user);

        // WHEN
        UserResponse userResponseTest = userService.createUser(userCreationRequest);

        // THEN
        Assertions.assertThat(userResponseTest.getId()).isEqualTo(1);
        Assertions.assertThat(userResponseTest.getUsername()).isEqualTo("tester");
        Assertions.assertThat(userResponseTest.getFirstName()).isEqualTo("Test");
        Assertions.assertThat(userResponseTest.getLastName()).isEqualTo("User");
        Assertions.assertThat(userResponseTest.getBirthday()).isEqualTo(birthDate);
    }

    @Test
    void createUser_existingUsername_fail() {
        // GIVEN
        when(userRepository.existsByUsername(anyString()))
                .thenReturn(true);

        // WHEN
        AppException exception = assertThrows(AppException.class, () ->
                userService.createUser(userCreationRequest)
        );

        // THEN
        Assertions.assertThat(exception.getErrorCode().getCode()).isEqualTo(1002);
    }

    @Test
    @WithMockUser(username = "tester")
    void getMyInfo_success() {
        // GIVEN
        when(userRepository.findByUsername(anyString()))
                .thenReturn(Optional.of(user));

        // WHEN
        UserResponse userResponseTest = userService.getMyInfo();

        // THEN
        Assertions.assertThat(userResponseTest.getId()).isEqualTo(1);
        Assertions.assertThat(userResponseTest.getUsername()).isEqualTo("tester");
        Assertions.assertThat(userResponseTest.getFirstName()).isEqualTo("Test");
        Assertions.assertThat(userResponseTest.getLastName()).isEqualTo("User");
        Assertions.assertThat(userResponseTest.getBirthday()).isEqualTo(birthDate);
    }

    @Test
    @WithMockUser(username = "tester")
    void getMyInfo_userNotFound_error() {
        // GIVEN
        when(userRepository.findByUsername(anyString()))
                .thenReturn(Optional.empty());

        // WHEN
        AppException exception = assertThrows(AppException.class, () -> userService.getMyInfo());

        // THEN
        Assertions.assertThat(exception.getErrorCode().getCode()).isEqualTo(1006);
    }

}
