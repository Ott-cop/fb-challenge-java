package com.fb.api.modules.infrastructure.database.jpa.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fb.api.modules.infrastructure.database.jpa.entity.UserJPA;

public interface SpringUserRepository extends JpaRepository<UserJPA, UUID> {
    
}
