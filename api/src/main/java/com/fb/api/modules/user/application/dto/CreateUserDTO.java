package com.fb.api.modules.user.application.dto;

import com.fb.api.shared.validators.cpf.CPF;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUserDTO {

    @Size(min = 3, max = 255)
    private String name;

    @Email
    @Size(min = 3, max = 100)
    private String email;

    @CPF
    private String cpf;

    @Size(min = 8, max = 255)
    private String password;

}
