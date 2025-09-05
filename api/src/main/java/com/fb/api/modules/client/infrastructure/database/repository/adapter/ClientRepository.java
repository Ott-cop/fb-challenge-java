package com.fb.api.modules.client.infrastructure.database.repository.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.fb.api.modules.client.domain.entity.Client;
import com.fb.api.modules.client.domain.repository.ClientRepositoryInterface;
import com.fb.api.modules.infrastructure.database.jpa.repository.SpringClientRepository;

@Repository
public class ClientRepository implements ClientRepositoryInterface {

    private final SpringClientRepository springClientRepository;

    public ClientRepository(SpringClientRepository springClientRepository) {
        this.springClientRepository = springClientRepository;
    }

    @Override
    public void save(Client client) {
        
    }

    @Override
    public void deleteById(UUID id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Optional<Client> findById(UUID id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public List<Client> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }
    
}
