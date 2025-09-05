package com.fb.api.modules.client.domain.entity;

import java.util.UUID;

public class Address {
    private final UUID id;
    private String cep;
    private String street;
    private String number;
    private String complement;
    private String neighborhood;
    private String city;
    private String state;
    private String country;
    private String clientId;

    public Address(
        UUID id,
        String cep, 
        String street,
        String number,
        String complement,
        String neighborhood,
        String city,
        String state,
        String country,
        String clientId
    ) {
        this.id = id;
        this.cep = cep;
        this.street = street;
        this.number = number;
        this.complement = complement;
        this.neighborhood = neighborhood;
        this.city = city;
        this.state = state;
        this.country = country;
        this.clientId = clientId;
    }
    
}
