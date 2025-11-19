package com.security;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component("authz")
public class AuthorizationChecker {

    public boolean checkUserId(UUID pathUserId) {
        // The userId (UUID string) is stored in the details field by JwtFilter.
        // This is done to perform identity check for the Client role.
        String jwtUserId = (String) SecurityContextHolder.getContext().getAuthentication().getDetails();

        // Compare the UUID in the path with the UUID from the JWT
        return pathUserId.toString().equals(jwtUserId);
    }
}