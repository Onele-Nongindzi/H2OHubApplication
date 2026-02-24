package com.example.H2OHUB.controller;

import com.example.H2OHUB.dto.SettingRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
@CrossOrigin(origins = "*")
public class SettingController {

    // In-memory storage (replace with DB later)
    private String fullName = "Onele Nongindzi";
    private String phone = "+27 82 123 4567";
    private boolean emailNotifications = true;
    private boolean smsNotifications = false;
    private boolean darkMode = false;

    @GetMapping
    public ResponseEntity<SettingRequest> getSettings() {
        return ResponseEntity.ok(new SettingRequest(
                fullName, phone, null, null,
                emailNotifications, smsNotifications, darkMode
        ));
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveSettings(@RequestBody SettingRequest request) {
        // Validate password change
        if (request.newPassword() != null && !request.newPassword().isBlank()) {
            if (request.currentPassword() == null || request.currentPassword().isBlank()) {
                return ResponseEntity.badRequest().body("Current password is required");
            }
            if (request.newPassword().length() < 6) {
                return ResponseEntity.badRequest().body("New password must be at least 6 characters");
            }
            // In real app: check current password + hash new one
        }

        // Update fields if provided
        if (request.fullName() != null) fullName = request.fullName();
        if (request.phone() != null) phone = request.phone();
        if (request.emailNotifications() != null) emailNotifications = request.emailNotifications();
        if (request.smsNotifications() != null) smsNotifications = request.smsNotifications();
        if (request.darkMode() != null) darkMode = request.darkMode();

        return ResponseEntity.ok("Settings saved successfully!");
    }
}