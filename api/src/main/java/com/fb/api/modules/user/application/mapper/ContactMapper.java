package com.fb.api.modules.user.application.mapper;

import com.fb.api.modules.infrastructure.database.jpa.entity.ClientJPA;
import com.fb.api.modules.infrastructure.database.jpa.entity.ContactJPA;
import com.fb.api.modules.user.domain.entity.Contact;

public class ContactMapper {
    // public static ContactJPA toJpa(Contact contact) {
    //     ClientJPA clientRef = new ClientJPA();
    //     clientRef.setId(contact.getClientId());

    //     return new ContactJPA(
    //         contact.getName(),
    //         contact.getPhone(),
    //         contact.getEmail(),
    //         clientRef
    //     );
    // }

    public static Contact toDomain(ContactJPA contactJPA) {
        return new Contact(
            contactJPA.getId(), 
            contactJPA.getName(), 
            contactJPA.getPhone(), 
            contactJPA.getEmail(), 
            contactJPA.getClient().getId()
        );
    }
    
}
