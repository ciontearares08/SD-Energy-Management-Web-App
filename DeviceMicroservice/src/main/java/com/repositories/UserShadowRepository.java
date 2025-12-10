package com.repositories;// package com.repositories;

import com.entities.UserShadow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserShadowRepository extends JpaRepository<UserShadow, UUID> {
}
