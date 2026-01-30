package com.portfolio.backend.controller;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.portfolio.backend.dto.UserRequestDto;
import com.portfolio.backend.dto.UserResponseDto;
import com.portfolio.backend.entity.ApiResponse;
import com.portfolio.backend.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    private static final Logger log =
            LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
        System.out.println("HII");
        
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDto>> createUser(
            @Valid @RequestBody UserRequestDto dto) {

        log.info("Creating user with email={}", dto.getEmail());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "User created successfully",
                        userService.createUser(dto)
                ));
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> getUserById(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "User fetched successfully",
                        userService.getUserById(id)
                )
        );
    }

    // GET ALL
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> getAllUsers() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Users fetched successfully",
                        userService.getAllUsers()
                )
        );
    }

    // PAGINATION
    @GetMapping
    public ResponseEntity<ApiResponse<Page<UserResponseDto>>> getUsers(
            @RequestParam(name = "page", defaultValue = "0") Integer page,
            @RequestParam(name = "size", defaultValue = "10") Integer size,
            @RequestParam(name = "sortBy", defaultValue = "id") String sortBy) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Users fetched successfully",
                        userService.getUsers(page, size, sortBy)
                )
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> updateUser(
            @PathVariable("id") Long id,
            @Valid @RequestBody UserRequestDto dto) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "User updated successfully",
                        userService.updateUser(id, dto)
                )
        );
    }

    // PATCH
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> patchUser(
            @PathVariable("id") Long id,
            @RequestBody UserRequestDto dto) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "User partially updated",
                        userService.patchUser(id, dto)
                )
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(
            @PathVariable("id") Long id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "User deleted successfully",
                        null
                )
        );
    }
}











































//@PostMapping("/addUser")
//public ResponseEntity<User> create(@RequestBody User user) {
//
//    logger.info("Request received to create user: {}", user);
//
//    User savedUser = userService.save(user);
//
//    logger.info("User saved successfully: {}", savedUser);
//
//    return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
//}

