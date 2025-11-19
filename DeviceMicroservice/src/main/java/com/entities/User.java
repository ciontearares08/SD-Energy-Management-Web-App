package com.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    // CRITICAL: Missing fields needed for CRUD and assignment compliance
    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = true)
    private String address;

    @Column(nullable = true)
    private int age;

    public User() {}

    // Getters and Setters (Resolves "Cannot resolve method" errors)
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUsername() { return username; } // Resolves error
    public void setUsername(String username) { this.username = username; }

    public String getAddress() { return address; } // Resolves error
    public void setAddress(String address) { this.address = address; }

    public int getAge() { return age; } // Resolves error
    public void setAge(int age) { this.age = age; }
}