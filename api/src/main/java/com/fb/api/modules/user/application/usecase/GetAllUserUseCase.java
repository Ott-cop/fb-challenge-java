package com.fb.api.modules.user.application.usecase;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.fb.api.modules.user.application.dto.SafeUserDTO;
import com.fb.api.modules.user.application.mapper.UserMapper;
import com.fb.api.modules.user.domain.repository.UserRepositoryInterface;

@Service
public class GetAllUserUseCase {
    private final UserRepositoryInterface userRepository;

    public GetAllUserUseCase(UserRepositoryInterface userRepository) {
        this.userRepository = userRepository;
    }

    public List<SafeUserDTO> execute() {
        System.out.println("AQUIIIIIIIIIIIIII FOIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        return userRepository.findAll().stream()
            .map(UserMapper::toSafe)
            .collect(Collectors.toList());
    }
}
