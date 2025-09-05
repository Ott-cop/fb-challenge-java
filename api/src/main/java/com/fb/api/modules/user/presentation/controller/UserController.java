package com.fb.api.modules.user.presentation.controller;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fb.api.modules.user.application.dto.CreateUserDTO;
import com.fb.api.modules.user.application.dto.SafeUserDTO;
import com.fb.api.modules.user.application.usecase.CreateUserUseCase;
import com.fb.api.modules.user.application.usecase.GetAllUserUseCase;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final GetAllUserUseCase getAllUserUseCase;

    public UserController(CreateUserUseCase createUserUseCase, GetAllUserUseCase getAllUserUseCase) {
        this.createUserUseCase = createUserUseCase;
        this.getAllUserUseCase = getAllUserUseCase;
    }

    @GetMapping
    public List<SafeUserDTO> getAll() {
        return this.getAllUserUseCase.execute();
    }

    @PostMapping
    public void create(@RequestBody @Valid CreateUserDTO dto) {
        this.createUserUseCase.execute(dto);
    }
}
