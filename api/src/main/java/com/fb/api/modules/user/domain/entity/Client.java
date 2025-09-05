package com.fb.api.modules.user.domain.entity;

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

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }
}
