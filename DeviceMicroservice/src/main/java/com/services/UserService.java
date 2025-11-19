package com.services;

import com.dtos.UserDTO;
import com.dtos.UserDetailsDTO;
import com.dtos.builders.UserBuilder;
import com.entities.User;
import com.handlers.exceptions.model.ResourceNotFoundException;
import com.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDTO> findUsers() {
        List<User> userList = userRepository.findAll();
        return userList.stream()
                .map(UserBuilder::toUserDTO)
                .collect(Collectors.toList());
    }

    public UserDetailsDTO findUserById(UUID id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (!userOptional.isPresent()) {
            LOGGER.error("User with id {} was not found in db", id);
            throw new ResourceNotFoundException(User.class.getSimpleName() + " with id: " + id);
        }
        return UserBuilder.toUserDetailsDTO(userOptional.get());
    }

    public UUID insert(UserDetailsDTO userDTO) {
        User user = UserBuilder.toEntity(userDTO);
        user = userRepository.save(user);
        LOGGER.debug("User with id {} was inserted in db", user.getId());
        return user.getId();
    }

    public UserDetailsDTO update(UUID id, UserDetailsDTO userDTO) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    existingUser.setName(userDTO.getName());
                    User updated = userRepository.save(existingUser);
                    LOGGER.debug("User with id {} was updated in db", updated.getId());
                    return UserBuilder.toUserDetailsDTO(updated);
                })
                .orElseThrow(() -> {
                    LOGGER.error("User with id {} was not found for update", id);
                    return new ResourceNotFoundException("User with id: " + id);
                });
    }

    public void delete(UUID id) {
        if (!userRepository.existsById(id)) {
            LOGGER.error("User with id {} was not found for deletion", id);
            throw new ResourceNotFoundException("User with id: " + id);
        }
        userRepository.deleteById(id);
        LOGGER.debug("User with id {} was deleted from db", id);
    }

}
