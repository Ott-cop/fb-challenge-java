package com.fb.api.modules.user.application.usecase;

import org.springframework.stereotype.Service;

import com.fb.api.modules.user.application.dto.CreateUserDTO;
import com.fb.api.modules.user.application.mapper.UserMapper;
import com.fb.api.modules.user.domain.repository.UserRepositoryInterface;

@Service
public class CreateUserUseCase {
    private final UserRepositoryInterface userRepository;

    public CreateUserUseCase(UserRepositoryInterface userRepository) {
        this.userRepository = userRepository;
    }

    public void execute(CreateUserDTO dto) {
        userRepository.save(UserMapper.toDomain(dto));
    }
}
