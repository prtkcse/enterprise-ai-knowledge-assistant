CREATE TABLE documents
(
    id                  UUID PRIMARY KEY,
    file_name            VARCHAR(500) NOT NULL,
    original_file_name   VARCHAR(500) NOT NULL,
    content_type         VARCHAR(255),
    file_size            BIGINT,
    checksum              VARCHAR(64),
    status                VARCHAR(30) NOT NULL,
    chunk_count           INTEGER DEFAULT 0,
    error_message          TEXT,
    uploaded_at            TIMESTAMP NOT NULL,
    processed_at            TIMESTAMP
);

CREATE INDEX idx_documents_status
ON documents(status);

CREATE INDEX idx_documents_uploaded_at
ON documents(uploaded_at DESC);

CREATE UNIQUE INDEX uk_documents_checksum
ON documents(checksum);