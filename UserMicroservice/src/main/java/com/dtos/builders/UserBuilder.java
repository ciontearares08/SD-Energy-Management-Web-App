package com.dtos.builders;

import com.dtos.UserDetailsDTO;
import com.entities.User;

public class UserBuilder {

    public static UserDetailsDTO toUserDetailsDTO(User user) {
        UserDetailsDTO dto = new UserDetailsDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setAddress(user.getAddress());
        dto.setAge(user.getAge());
        dto.setRole(user.getRole());
        return dto; // DO NOT SET PASSWORD
    }

    public static User toEntity(UserDetailsDTO dto) {
        return new User(
                dto.getName(),
                dto.getAddress(),
                dto.getAge(),
                dto.getRole()
        );
    }
}
