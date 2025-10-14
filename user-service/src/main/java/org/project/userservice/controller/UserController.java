package org.project.userservice.controller;

import org.project.userservice.dto.UserDTO;
import org.project.userservice.request.UserRequest;
import org.project.userservice.response.UserResponse;
import org.project.userservice.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.function.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/user-service")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<String> getUsers() {
        return List.of("Alice", "Bob", "Charlie");
    }

    @PostMapping("/createuser")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        UserDTO userDTO = UserDTO.builder()
                .id(request.getId())
                .name(request.getName())
                .address(request.getAddress())
                .passwerd(request.getPasswerd())
                .build();

        userService.createUser(userDTO);

        return ResponseEntity.ok(UserResponse.builder()
                .id(userDTO.getId())
                .name(userDTO.getName())
                .address(userDTO.getAddress())
                .passwerd(userDTO.getPasswerd())
                .build());
    }
}