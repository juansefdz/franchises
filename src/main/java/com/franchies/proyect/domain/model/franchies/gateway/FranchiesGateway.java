package com.franchies.proyect.domain.model.franchies.gateway;

import com.franchies.proyect.domain.model.franchies.FranchiesEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface FranchiesGateway {

    public FranchiesEntity save(FranchiesEntity franchies);
    public Optional<FranchiesEntity> findById(UUID id);
    public List<FranchiesEntity> findAll();
    public void delete(UUID id);
    
}
