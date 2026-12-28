package com.ccyr.ciams.user;

import org.springframework.web.bind.annotation.RestController;

import com.ccyr.ciams.user.dtos.CreateUserRequest;
import com.ccyr.ciams.user.dtos.UpdateUserRequest;
import com.ccyr.ciams.user.dtos.UserResponse;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // @GetMapping("/{role}/{buildingId}/{isActive}/{search}")
    // public Page<UserResponse> filterUsers(
    // @PathVariable Role role,
    // @PathVariable Long buildingId,
    // @PathVariable Boolean isActive,
    // @PathVariable String search,
    // @RequestParam(name = "page", defaultValue = "0") Integer page,
    // @RequestParam(name = "size", defaultValue = "10") Integer size){
    // Pageable pageable = PageRequest.of(page, size);
    // return userService.searchUsers(role, buildingId, isActive, search, pageable);
    // }

    // @GetMapping("/by-email")
    // public UserResponse getUserByEmail(@RequestParam String email) {
    // return userService.getUserByEmail(email);
    // }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping
    public Page<UserResponse> searchUsers(
            @RequestParam(required = false) Role role,
            @RequestParam(required = false) Long buildingId,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(required = false) String search,
            @RequestParam(name = "page", defaultValue = "0") Integer page,
            @RequestParam(name = "size", defaultValue = "10") Integer size) {
        Pageable pageable = PageRequest.of(page, size);
        if (role != null || buildingId != null || isActive != null || (search != null && !search.isBlank())) {
            return userService.searchUsers(role, buildingId, isActive, search, pageable);
        }
        return userService.getAllUsers(pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        return userService.createUser(createUserRequest);
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserRequest updateUserRequest) {
        return userService.updateUser(id, updateUserRequest);
    }

    @PatchMapping("/{id}")
    public UserResponse toggleActiveness(@PathVariable Long id) {
        return userService.toggleUserActiveness(id);
    }
}
