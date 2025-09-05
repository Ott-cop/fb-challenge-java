package com.fb.api.modules.client.domain.entity;

import java.util.UUID;

public class Contact {
    private final UUID id;
    private String name;
    private String phone;
    private String email;
    private UUID clientId;

    public Contact(UUID id, String name, String phone, String email, UUID clientId) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.clientId = clientId;
    }
}
