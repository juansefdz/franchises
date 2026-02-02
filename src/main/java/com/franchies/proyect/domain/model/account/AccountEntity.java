package com.franchies.proyect.domain.model.account;

import java.util.UUID;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;

@Data
@Builder (toBuilder = true)
public class AccountEntity {
    
    private UUID id;
    private String email;
    private String password;
    private String role;
    private UUID userId;
    private Instant createdAt;
    private Instant updatedAt;
}
