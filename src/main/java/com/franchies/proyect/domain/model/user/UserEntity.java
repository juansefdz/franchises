package com.franchies.proyect.domain.model.user;

import java.util.UUID;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;

@Data
@Builder (toBuilder = true)
public class UserEntity {
    
    private UUID id;
    private String name;
    private String lastName;
    private String role;
    private Instant createdAt;
    private Instant updatedAt;
}
