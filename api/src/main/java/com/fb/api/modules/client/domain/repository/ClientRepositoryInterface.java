package com.fb.api.modules.client.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.fb.api.modules.client.domain.entity.Client;

public interface ClientRepositoryInterface {
    void save(Client client);
    
    void deleteById(UUID id);
    
    Optional<Client> findById(UUID id);

    List<Client> findAll();

}
