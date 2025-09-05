package com.fb.api.modules.user.application.mapper;

import com.fb.api.modules.infrastructure.database.jpa.entity.DocumentJPA;
import com.fb.api.modules.user.domain.entity.Document;

public class DocumentMapper {
    public static Document toDomain(DocumentJPA documentJPA) {
        return new Document(
            documentJPA.getId(), 
            documentJPA.getDocumentType(), 
            documentJPA.getNumber(), 
            documentJPA.getClient().getId()
        );
    }
}
