package com.thinh.demo.dto.request;

import com.thinh.demo.validation.annotation.BirthdayConstraint;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserUpdateRequest {
    @Size(min = 8, message = "")
    String password;
    String firstName;
    String lastName;
    @BirthdayConstraint(min = 15)
    LocalDate birthday;
    Set<String> roles;
}
