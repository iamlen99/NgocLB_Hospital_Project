package com.ra.base_spring_boot.controller;


import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.UserRequest;
import com.ra.base_spring_boot.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<?> handleCreateUser(@Valid @RequestBody UserRequest userRequest)
    {
        userService.addUser(userRequest);
        return ResponseEntity.created(URI.create("api/admin/users")).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data("Created new user successfully")
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> handleGetAllUsers(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(userService.getAllUsers(page, size))
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> handleGetUserById(@PathVariable Long id)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(userService.findById(id))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> handleUpdateUser(
            @Valid @RequestBody UserRequest userRequest,
            @PathVariable Long id)
    {
        userService.updateUser(id, userRequest);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Updated user successfully")
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> handleDeleteUser(@PathVariable Long id)
    {
        userService.deleteUser(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Deleted user successfully")
                        .build()
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> handleChangeStatusUser(
            @PathVariable Long id,
            @RequestParam Boolean status)
    {
        userService.changeStatus(id, status);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Change user's status successfully")
                        .build()
        );
    }
}
