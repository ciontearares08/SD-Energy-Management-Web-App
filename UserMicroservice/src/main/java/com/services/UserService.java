package com.services;

import com.dtos.SyncEvent;
import com.dtos.UserDetailsDTO;
import com.dtos.builders.UserBuilder;
import com.entities.User;
import com.rabbitmq.SyncProducer;
import com.handlers.exceptions.model.ResourceNotFoundException;
import com.repositories.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final SyncProducer syncProducer;
    private final RestTemplate restTemplate = new RestTemplate();

    public UserService(UserRepository userRepository, SyncProducer syncProducer) {
        this.userRepository = userRepository;
        this.syncProducer = syncProducer;
    }

    public List<UserDetailsDTO> findUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserBuilder::toUserDetailsDTO)
                .toList();
    }

    public UserDetailsDTO findUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id));
        return UserBuilder.toUserDetailsDTO(user);
    }

    public User insert(UserDetailsDTO dto) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("username", dto.getName());
        payload.put("password", dto.getPassword());
        payload.put("role", dto.getRole().toUpperCase());

        var response = restTemplate.postForEntity(
                "http://auth-service:8082/auth/register",
                payload,
                Map.class
        );

        if (response.getBody() == null || !response.getBody().containsKey("id")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Auth-service did not return an ID!"
            );
        }

        UUID newId = UUID.fromString((String) response.getBody().get("id"));

        User user = new User();
        user.setId(newId);
        user.setName(dto.getName());
        user.setRole(dto.getRole().toUpperCase());
        user.setAge(dto.getAge());
        user.setAddress(dto.getAddress());

        User saved = userRepository.save(user);

        SyncEvent event = new SyncEvent();
        event.setEventType("USER_CREATED");
        event.setUserId(saved.getId());
        event.setUsername(saved.getName());
        syncProducer.send(event);

        return saved;
    }

    public UserDetailsDTO update(UUID id, UserDetailsDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id));

        user.setName(dto.getName());
        user.setAddress(dto.getAddress());
        user.setAge(dto.getAge());
        user.setRole(dto.getRole());

        userRepository.save(user);

        return UserBuilder.toUserDetailsDTO(user);
    }

    public void delete(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User with id " + id);
        }
        userRepository.deleteById(id);
    }

    public void createFromAuth(Map<String, Object> data) {
        UUID id = UUID.fromString((String) data.get("id"));
        String name = (String) data.get("name");
        String role = (String) data.get("role");

        User user = new User();     // 👈 folosim constructorul gol
        user.setId(id);
        user.setName(name);
        user.setRole(role);
        user.setAge(0);
        user.setAddress("-");

        User saved = userRepository.save(user);

        // 👉 trimitem event de sync
        SyncEvent event = new SyncEvent();
        event.setEventType("USER_CREATED");
        event.setUserId(saved.getId());
        event.setUsername(saved.getName());
        syncProducer.send(event);
    }


}
