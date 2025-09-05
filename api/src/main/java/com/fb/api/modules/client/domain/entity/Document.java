package com.fb.api.modules.client.domain.entity;

import java.util.UUID;

import com.fb.api.modules.client.domain.type.DocumentType;

public class Document {
    private final UUID id;
    private DocumentType documentType;
    private String number;
    private UUID clientId;

    public Document(UUID id, DocumentType documentType, String number, UUID clientId) {
        this.id = id;
        this.documentType = documentType;
        this.number = number;
        this.clientId = clientId;
    }
}
