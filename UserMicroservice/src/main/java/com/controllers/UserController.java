package com.controllers;

import com.dtos.UserDetailsDTO;
import com.entities.User;
import com.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    @GetMapping
    public ResponseEntity<List<UserDetailsDTO>> getAll() {
        return ResponseEntity.ok(userService.findUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDetailsDTO> getOne(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.findUserById(id));
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody UserDetailsDTO dto) {
        userService.insert(dto);
        return ResponseEntity.ok().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<UserDetailsDTO> update(
            @PathVariable UUID id,
            @Valid @RequestBody UserDetailsDTO dto
    ) {
        return ResponseEntity.ok(userService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/register-from-auth")
    public ResponseEntity<Void> createFromAuth(@RequestBody Map<String, Object> data) {
        userService.createFromAuth(data);
        return ResponseEntity.ok().build();
    }


}
