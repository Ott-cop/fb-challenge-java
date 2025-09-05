package com.fb.api.modules.infrastructure.database.jpa.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fb.api.modules.infrastructure.database.jpa.entity.ClientJPA;

public interface SpringClientRepository extends JpaRepository<ClientJPA, UUID> {
    
}
