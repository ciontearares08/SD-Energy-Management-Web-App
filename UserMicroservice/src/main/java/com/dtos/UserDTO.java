package com.dtos;

import java.util.UUID;

public class UserDTO {

    private UUID id;
    private String name;
    private String address;
    private Integer age;
    private String role;

    public UserDTO() {}

    public UserDTO(UUID id, String name, String address, Integer age, String role) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.age = age;
        this.role = role;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public Integer getAge() { return age; }
    public String getRole() { return role; }
}
