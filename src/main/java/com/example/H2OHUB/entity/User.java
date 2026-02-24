package com.example.H2OHUB.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private String phone;

    // Hashed password (BCrypt)
    private String password;

    // Optional: pre-calculated initials (e.g. "AT")
    private String avatarInitials;

    @Enumerated(EnumType.STRING)
    private Role role = Role.CUSTOMER;  // default

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    private LocalDate joinedDate = LocalDate.now();

    private boolean superAdmin = false;

    // ==================== Constructors ====================
    public User() {}

    public User(String fullName, String email, String password, String phone, Role role, boolean superAdmin) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.role = role;
        this.superAdmin = superAdmin;
        this.avatarInitials = generateInitials(fullName);
        this.status = (role == Role.ADMIN || superAdmin) ? Status.ACTIVE : Status.PENDING;
    }

    // Auto-generate initials from name
    private String generateInitials(String name) {
        if (name == null || name.trim().isEmpty()) return "??";
        String[] parts = name.trim().split("\\s+");
        if (parts.length == 1) return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase();
        return (parts[0].charAt(0) + "" + parts[parts.length - 1].charAt(0)).toUpperCase();
    }

    // ==================== Getters & Setters ====================
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        this.fullName = fullName;
        this.avatarInitials = generateInitials(fullName); // update initials when name changes
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getAvatarInitials() { return avatarInitials == null ? "??" : avatarInitials; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public LocalDate getJoinedDate() { return joinedDate; }
    public void setJoinedDate(LocalDate joinedDate) { this.joinedDate = joinedDate; }

    public boolean isSuperAdmin() { return superAdmin; }
    public void setSuperAdmin(boolean superAdmin) { this.superAdmin = superAdmin; }
}