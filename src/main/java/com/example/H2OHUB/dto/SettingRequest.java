package com.example.H2OHUB.dto;

public record SettingRequest(
        String fullName,
        String phone,
        String currentPassword,
        String newPassword,
        Boolean emailNotifications,
        Boolean smsNotifications,
        Boolean darkMode
) {}