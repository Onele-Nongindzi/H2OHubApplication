package com.example.H2OHUB.services;

import com.example.H2OHUB.dto.UserResponseDTO;
import com.example.H2OHUB.entity.Role;
import com.example.H2OHUB.entity.Status;
import com.example.H2OHUB.entity.User;
import com.example.H2OHUB.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

@Service
public class UserServices {

    private final UserRepository userRepository;

    public UserServices(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDTO> getAllUsers(String search, String roleFilter) {
        List<User> users = userRepository.findAll();

        if (search != null && !search.isBlank()) {
            users = userRepository.findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrPhoneContaining(
                    search, search, search);
        }

        if (roleFilter != null && !roleFilter.equals("All Roles") && !roleFilter.isBlank()) {
            users = users.stream()
                    .filter(u -> u.getRole().name().equalsIgnoreCase(roleFilter))
                    .toList();
        }

        return users.stream().map(this::toDTO).toList();
    }

    public Map<String, Long> getStats() {
        List<User> all = userRepository.findAll();
        return Map.of(
                "totalUsers", (long) all.size(),
                "activeToday", all.stream().filter(u -> u.getStatus() == Status.ACTIVE).count(),
                "pendingApproval", all.stream().filter(u -> u.getStatus() == Status.PENDING).count(),
                "adminsAndStaff", all.stream()
                        .filter(u -> u.getRole() == Role.ADMIN || u.getRole() == Role.STAFF).count()
        );
    }

    public UserResponseDTO approve(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setStatus(Status.ACTIVE);
        return toDTO(userRepository.save(user));
    }

    public UserResponseDTO reject(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setStatus(Status.REJECTED);
        return toDTO(userRepository.save(user));
    }

    private UserResponseDTO toDTO(User u) {
        String roleDisplay = u.isSuperAdmin() ? "Super Administrator" :
                switch (u.getRole()) {
                    case ADMIN -> "Admin";
                    case STAFF -> "Staff";
                    case DRIVER -> "Driver";
                    default -> "Customer";
                };

        return new UserResponseDTO(
                u.getId(), u.getFullName(), u.getEmail(), u.getPhone(),
                u.getAvatarInitials(), u.getRole(), u.getStatus(),
                u.getJoinedDate(), u.isSuperAdmin(), roleDisplay
        );
    }
}