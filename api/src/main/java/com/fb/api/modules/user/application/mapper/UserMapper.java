package com.fb.api.modules.user.application.mapper;

import java.util.stream.Collectors;

import com.fb.api.modules.infrastructure.database.jpa.entity.UserJPA;
import com.fb.api.modules.user.application.dto.CreateUserDTO;
import com.fb.api.modules.user.application.dto.SafeUserDTO;
import com.fb.api.modules.user.domain.entity.User;

public class UserMapper {
    public static UserJPA toJpa(User user) {
        UserJPA entity = new UserJPA();
        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setEmail(user.getEmail());
        entity.setCPf(user.getCpf());
        entity.setPassword(user.getPassword());
        
        return entity;
    }

    public static User toDomain(UserJPA userJPA) {
        return new User(
            userJPA.getId(), 
            userJPA.getName(), 
            userJPA.getEmail(), 
            userJPA.getCpf(), 
            userJPA.getPassword(), 
            userJPA.getClients().stream()
                .map(ClientMapper::toDomain)
                .collect(Collectors.toList())
        );
    }

    public static User toDomain(CreateUserDTO dto) {
        return new User(
            null, 
            dto.getName(), 
            dto.getEmail(), 
            dto.getCpf(), 
            dto.getPassword(), 
            null
        );
    }

    public static SafeUserDTO toSafe(User user) {
        return new SafeUserDTO(
          user.getName(),
          user.getEmail(),
          user.getCpf()  
        );
    }
}
