package com.fb.api.modules.user.domain.entity;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {

    private final UUID id;

    private String name;
    
    private String email;

    private String cpf;

    private String password;

    private List<Client> clients;

    public User(UUID id, String name, String email, String cpf, String password, List<Client> clients) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.cpf = cpf;
        this.password = password;
        this.clients = clients != null ? clients : new ArrayList<>();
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Client> getClients() {
        return clients;
    }

    public void setClients(List<Client> clients) {
        this.clients = clients;
    }
}
