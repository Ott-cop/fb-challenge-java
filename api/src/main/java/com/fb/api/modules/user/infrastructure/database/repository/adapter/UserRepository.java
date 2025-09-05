package com.fb.api.modules.user.infrastructure.database.repository.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.fb.api.modules.infrastructure.database.jpa.repository.SpringUserRepository;
import com.fb.api.modules.user.application.mapper.UserMapper;
import com.fb.api.modules.user.domain.entity.User;
import com.fb.api.modules.user.domain.repository.UserRepositoryInterface;

@Repository
public class UserRepository implements UserRepositoryInterface {

    private final SpringUserRepository springUserRepository;

    public UserRepository(SpringUserRepository springUserRepository) {
        this.springUserRepository = springUserRepository;
    }

    @Override
    public void save(User user) {
        this.springUserRepository.saveAndFlush(UserMapper.toJpa(user));
    }

    @Override
    public void deleteById(UUID id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Optional<User> findById(UUID id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public List<User> findAll() {
        return this.springUserRepository.findAll().stream()
            .map(UserMapper::toDomain)
            .collect(Collectors.toList());
    }

    
}
