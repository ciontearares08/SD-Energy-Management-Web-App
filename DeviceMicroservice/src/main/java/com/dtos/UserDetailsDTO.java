package com.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class UserDetailsDTO {

    private UUID id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Age is required")
    private Integer age;

    public UserDetailsDTO() {}

    public UserDetailsDTO(UUID id, String name, String username, String address, Integer age) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.address = address;
        this.age = age;
    }

    public UserDetailsDTO(String name, String username, String address, Integer age) {
        this.name = name;
        this.username = username;
        this.address = address;
        this.age = age;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
