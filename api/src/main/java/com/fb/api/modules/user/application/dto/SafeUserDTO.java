package com.fb.api.modules.user.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SafeUserDTO {

    private String name;

    private String email;

    private String cpf;
}
