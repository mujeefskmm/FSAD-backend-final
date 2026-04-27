package com.workshop.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private String role;

    // 🔥 NEW FIELDS (ADDED)
    private String college;
    private String skills;
    private String bio;

    // ===== GETTERS =====
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    // 🔥 NEW GETTERS
    public String getCollege() { return college; }
    public String getSkills() { return skills; }
    public String getBio() { return bio; }

    // ===== SETTERS =====
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }

    // 🔥 NEW SETTERS
    public void setCollege(String college) { this.college = college; }
    public void setSkills(String skills) { this.skills = skills; }
    public void setBio(String bio) { this.bio = bio; }
}