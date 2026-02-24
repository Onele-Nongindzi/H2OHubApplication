package com.example.H2OHUB.dto;

import com.example.H2OHUB.entity.Role;
import com.example.H2OHUB.entity.Status;
import java.time.LocalDate;

public record UserResponseDTO(
        Long id,
        String fullName,
        String email,
        String phone,
        String avatarInitials,
        Role role,
        Status status,
        LocalDate joinedDate,
        boolean superAdmin,
        String roleDisplay
) {}
