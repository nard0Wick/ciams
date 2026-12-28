package com.ccyr.ciams.user.mapper;

import com.ccyr.ciams.building.Building;
import com.ccyr.ciams.user.User;
import com.ccyr.ciams.user.dtos.CreateUserRequest;
import com.ccyr.ciams.user.dtos.UserResponse;

public class UserMapper {
    public static User createUserRequestToUser(CreateUserRequest createUserRequest, Building building) {
        return new User(
                createUserRequest.name(),
                createUserRequest.lastName(),
                createUserRequest.email(),
                createUserRequest.password(),
                createUserRequest.role(),
                createUserRequest.isActive(),
                building
        );
    }

    public static UserResponse userToUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole(),
                user.isActive(),
                (user.getBuilding() != null) ? user.getBuilding().getId() : null);
    }
}
