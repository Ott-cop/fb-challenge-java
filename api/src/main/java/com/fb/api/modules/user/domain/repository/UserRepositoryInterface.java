package com.fb.api.modules.user.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.fb.api.modules.user.domain.entity.User;

public interface UserRepositoryInterface {
    void save(User user);
    
    void deleteById(UUID id);
    
    Optional<User> findById(UUID id);

    List<User> findAll();

}
