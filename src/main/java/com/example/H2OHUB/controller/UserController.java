package com.example.H2OHUB.controller;

import com.example.H2OHUB.dto.UserResponseDTO;
import com.example.H2OHUB.services.UserServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // Change to your frontend URL in production
public class UserController {

    private final UserServices userService;

    public UserController(UserServices userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDTO> getUsers(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "All Roles") String role) {
        return userService.getAllUsers(search, role);
    }

    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        return userService.getStats();
    }

    @PostMapping("/{id}/approve")
    public UserResponseDTO approve(@PathVariable Long id) {
        return userService.approve(id);
    }

    @PostMapping("/{id}/reject")
    public UserResponseDTO reject(@PathVariable Long id) {
        return userService.reject(id);
    }
}