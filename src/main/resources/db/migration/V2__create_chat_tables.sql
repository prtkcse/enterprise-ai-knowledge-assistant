CREATE TABLE chat_sessions
(
    id UUID PRIMARY KEY,
    session_name VARCHAR(255),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE TABLE chat_messages
(
    id UUID PRIMARY KEY,
    session_id UUID NOT NULL,
    role VARCHAR(30) NOT NULL,
    message TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_chat_messages_session
        FOREIGN KEY (session_id)
        REFERENCES chat_sessions(id)
        ON DELETE CASCADE
);

CREATE INDEX idx_chat_messages_session
ON chat_messages(session_id, created_at);