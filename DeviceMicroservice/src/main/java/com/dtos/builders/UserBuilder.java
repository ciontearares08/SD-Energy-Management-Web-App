package com.dtos.builders;

import com.dtos.UserDTO;
import com.dtos.UserDetailsDTO;
import com.entities.User;

public class UserBuilder {

    private UserBuilder() {}

    public static UserDTO toUserDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getUsername()
        );
    }

    public static UserDetailsDTO toUserDetailsDTO(User user) {
        return new UserDetailsDTO(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getAddress(),
                user.getAge()
        );
    }

    public static User toEntity(UserDetailsDTO dto) {
        User user = new User();
        user.setId(dto.getId());
        user.setName(dto.getName());
        user.setUsername(dto.getUsername());
        user.setAddress(dto.getAddress());
        user.setAge(dto.getAge());
        return user;
    }
}
