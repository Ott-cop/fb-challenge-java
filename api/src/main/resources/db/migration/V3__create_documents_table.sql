CREATE TABLE documents (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    document_type VARCHAR(10) NOT NULL,
    number VARCHAR(20) UNIQUE NOT NULL,

    client_id UUID UNIQUE NOT NULL,
    CONSTRAINT fk_documents_clients FOREIGN KEY (client_id) REFERENCES clients(id) ON DELETE CASCADE
);