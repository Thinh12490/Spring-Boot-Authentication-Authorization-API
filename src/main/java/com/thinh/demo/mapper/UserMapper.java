package com.thinh.demo.mapper;

import com.thinh.demo.dto.request.UserCreationRequest;
import com.thinh.demo.dto.request.UserUpdateRequest;
import com.thinh.demo.dto.response.UserResponse;
import com.thinh.demo.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "roles", ignore = true)
    User toUser(UserCreationRequest request);
    UserResponse toUserResponse(User user);
    @Mapping(target = "roles", ignore = true)
    void updateUser(@MappingTarget  User user, UserUpdateRequest request);
    List<UserResponse> toUserResponseList(List<User> users);
}
