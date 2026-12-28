package com.ccyr.ciams.user;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ccyr.ciams.building.Building;
import com.ccyr.ciams.building.BuildingRepository;
import com.ccyr.ciams.user.dtos.CreateUserRequest;
import com.ccyr.ciams.user.dtos.UpdateUserRequest;
import com.ccyr.ciams.user.dtos.UserResponse;
import com.ccyr.ciams.user.mapper.UserMapper;
import com.ccyr.ciams.utils.exceptions.DuplicateResourceException;
import com.ccyr.ciams.utils.exceptions.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;
    private final BuildingRepository buildingRepository;

    public UserService(UserRepository userRepository, BuildingRepository buildingRepository) {
        this.userRepository = userRepository;
        this.buildingRepository = buildingRepository;
    }

    public Page<UserResponse> getAllUsers(Pageable pageable){
        return userRepository.findAll(pageable).
            map(u -> UserMapper.userToUserResponse(u));
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id: " + id + " not found."));

        return UserMapper.userToUserResponse(user);
    }

    public UserResponse getUserByEmail(String email){
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("User with email: " + email + " not found."));
        
        return UserMapper.userToUserResponse(user);
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email().trim())) {
            throw new DuplicateResourceException(
                    "The email: " + request.email() + " is already associated to an account.");
        }
        Building building = null;
        if (request.buildingId() != null) {
            building = buildingRepository.findById(request.buildingId()).orElseThrow(
                    () -> new ResourceNotFoundException("Building not found with id: " + request.buildingId() + "."));
        }
        User user = UserMapper.createUserRequestToUser(request, building);
        User response = userRepository.save(user);
        return UserMapper.userToUserResponse(response);
    }

    @Transactional
    public UserResponse updateUser(Long userId, UpdateUserRequest updateRequest) {
        User user = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with id: " + userId + " not found."));

        user.setName(updateRequest.name());
        user.setLastName(updateRequest.lastName());
        user.setRole(updateRequest.role());
        Long buildingId = updateRequest.buildingId();
        Building newBuilding = null;
        if (buildingId != null) {
            newBuilding = buildingRepository.findById(buildingId)
                    .orElseThrow(
                            () -> new ResourceNotFoundException("Building with id: " + buildingId + " not found."));
        }
        user.setBuilding(newBuilding);
        // User updatedUser = userRepository.save(user);
        return UserMapper.userToUserResponse(user);
    }

    @Transactional
    public UserResponse toggleUserActiveness(Long userId) {
        User user = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with id: " + userId + " not found."));
        user.setActive(!user.isActive());
        // User updatedUser = userRepository.save(user);
        return UserMapper.userToUserResponse(user);
    }

    public Page<UserResponse> searchUsers(Role role, Long buildingId, Boolean isActive, String search, Pageable pageable){
        return userRepository.searchUsers(role, buildingId, isActive, search, pageable).
            map(u -> UserMapper.userToUserResponse(u));
    }

}
