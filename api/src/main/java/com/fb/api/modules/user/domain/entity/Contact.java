package com.fb.api.modules.user.domain.entity;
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

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UUID getClientId() {
        return clientId;
    }

    public void setClient(UUID clientId) {
        this.clientId = clientId;
    }
}
