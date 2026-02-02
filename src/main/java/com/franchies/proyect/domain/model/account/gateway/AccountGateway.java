package com.franchies.proyect.domain.model.account.gateway;

import com.franchies.proyect.domain.model.account.AccountEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountGateway {
    
    public AccountEntity save(AccountEntity account);
    public Optional<AccountEntity> findById(UUID id);
    public List<AccountEntity> findAll();
    public void delete(UUID id);
}
