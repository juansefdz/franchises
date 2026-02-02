package com.franchies.proyect.domain.model.franchies;

import java.time.Instant;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;


@Data
@Builder (toBuilder = true)
public class FranchiesEntity {

    private UUID id;
    private String name;
    private String address;
    private String phone;
    private String administratorName;
    private Instant createdAt;
    private Instant updatedAt;
}
