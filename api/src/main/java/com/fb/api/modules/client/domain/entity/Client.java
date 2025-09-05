package com.fb.api.modules.client.domain.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Client {
    private final UUID id;
    private String name;
    private Document document;
    private String email;
    private Address address;
    private List<Contact> contacts;

    public Client(UUID id, String name, Document document, String email, Address address, List<Contact> contacts) {
        this.id = id;
        this.name = name;
        this.document = document;
        this.email = email;
        this.address = address;
        this.contacts = contacts != null ? contacts : new ArrayList<>();
    }
}
