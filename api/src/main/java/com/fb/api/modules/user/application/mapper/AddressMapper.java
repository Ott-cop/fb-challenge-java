package com.fb.api.modules.user.application.mapper;

import com.fb.api.modules.infrastructure.database.jpa.entity.AddressJPA;
import com.fb.api.modules.infrastructure.database.jpa.entity.ClientJPA;
import com.fb.api.modules.user.domain.entity.Address;

public class AddressMapper {
    public static AddressJPA toJpa(Address address) {
        ClientJPA clientRef = new ClientJPA();
        clientRef.setId(address.getClientId()); 

        return new AddressJPA(
            address.getCep(),
            address.getStreet(),
            address.getNumber(),
            address.getComplement(),
            address.getNeighborhood(),
            address.getCity(),
            address.getState(),
            address.getCountry(),
            clientRef
        );
    }

    public static Address toDomain(AddressJPA addressJPA) {
        return new Address(
            addressJPA.getId(), 
            addressJPA.getCep(), 
            addressJPA.getStreet(), 
            addressJPA.getNumber(), 
            addressJPA.getComplement(), 
            addressJPA.getNeighborhood(), 
            addressJPA.getCity(), 
            addressJPA.getState(), 
            addressJPA.getCountry(), 
            addressJPA.getClient().getId()
        );
    }
}
