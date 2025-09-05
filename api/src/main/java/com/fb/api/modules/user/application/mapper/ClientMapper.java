package com.fb.api.modules.user.application.mapper;

import java.util.stream.Collectors;

import com.fb.api.modules.infrastructure.database.jpa.entity.ClientJPA;
import com.fb.api.modules.user.domain.entity.Client;

public class ClientMapper {
    // public static ClientJPA toJpa(Client client) {
    //     // ClientJPA clientRef = new ClientJPA();
    //     // clientRef.setId(client.getId());
    //     ClientJPA clientJPA = new ClientJPA();
    //     clientJPA.setId(client.getId());
    //     clientJPA.setName(client.getName());
    //     // clientJPA.setDocument(client.getDocument());
    //     clientJPA.setEmail(client.getEmail());
    //     // clientJPA.setAddress(client.getAddress());
    //     clientJPA.setContacts(null);
    //     clientJPA.setUser(null);

    //     return 
    // }

    public static Client toDomain(ClientJPA clientJPA) {
        return new Client(
            clientJPA.getId(), 
            clientJPA.getName(), 
            DocumentMapper.toDomain(clientJPA.getDocument()), 
            clientJPA.getEmail(), 
            AddressMapper.toDomain(clientJPA.getAddress()), 
            clientJPA.getContacts().stream()
                .map(ContactMapper::toDomain)
                .collect(Collectors.toList())
        );


    }
}
