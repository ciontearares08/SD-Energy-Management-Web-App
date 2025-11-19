package com.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "users")
public class User {

    @Id
    private UUID id;

    private String name;
    private String address;
    private int age;
    private String role; // ADMIN or CLIENT

    public User() {}

    public User(String name, String address, int age, String role) {
        this.name = name;
        this.address = address;
        this.age = age;
        this.role = role;
    }

    public UUID getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public void setId(UUID id) {
        this.id = id;
    }

}
