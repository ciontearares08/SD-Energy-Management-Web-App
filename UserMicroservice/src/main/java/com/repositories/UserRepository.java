package com.repositories;

import com.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    List<User> findByName(String name);

    @Query("SELECT u FROM User u WHERE u.name = :name AND u.age >= 60")
    Optional<User> findSeniorsByName(@Param("name") String name);
}
