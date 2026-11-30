# Enterprise AI Knowledge Assistant

An enterprise-grade Retrieval-Augmented Generation (RAG) platform built using Java, Spring Boot, Spring AI, Ollama, PostgreSQL and pgvector.

The application enables users to upload documents and interact with an AI assistant that answers questions using relevant information retrieved from the uploaded knowledge base.

## Architecture

- Java 21
- Spring Boot 3.5
- Spring AI
- Ollama
- Llama 3.1
- nomic-embed-text
- PostgreSQL 17
- pgvector
- Apache Tika
- Maven
- Google Jib
- Docker Desktop

## Key Features

- Document ingestion pipeline
- PDF, DOCX, TXT, Markdown and HTML text extraction
- Document checksum-based duplicate detection
- Document chunking with overlap
- Local embedding generation
- Vector similarity search
- Retrieval-Augmented Generation
- Context-grounded AI responses
- Source attribution
- REST API
- OpenAPI / Swagger
- PostgreSQL persistence
- Docker Compose environment
- Google Jib container image building
- Spring Boot Actuator monitoring
- Micrometer metrics

## RAG Pipeline

1. Upload a document.
2. Extract text using Apache Tika.
3. Divide text into overlapping chunks.
4. Generate embeddings using Ollama.
5. Store chunks and embeddings in PostgreSQL using pgvector.
6. Submit a user question.
7. Generate query embeddings.
8. Retrieve semantically relevant chunks.
9. Construct an LLM prompt with the retrieved context.
10. Generate an answer using Ollama.
11. Return the answer and source references.

## Sonar Cloud Integration
Project's Sonar Cloud link : https://sonarcloud.io/project/overview?id=prtkcse_enterprise-ai-knowledge-assistant

Project's Sonar Cloud Dashboard Screenshot

<img width="873" height="467" alt="image" src="https://github.com/user-attachments/assets/cbd13159-e9b8-4b98-ae1e-8e03156f5aa1" />


## Prerequisites

- Java 21
- Maven 3.9+
- Docker Desktop
- Ollama

## Start Infrastructure

```bash
docker compose up -d postgres ollama
```

## Download Models

```bash
docker exec -it knowledge-ollama ollama pull llama3.1:8b
docker exec -it knowledge-ollama ollama pull nomic-embed-text
```

## Run Application

```bash
mvn clean spring-boot:run
```

## Swagger

http://localhost:8080/swagger-ui.html

## Upload Document

```bash
curl -X POST http://localhost:8080/api/v1/documents \
  -F "file=@document.pdf"
```

## Ask Question

```bash
curl -X POST http://localhost:8080/api/v1/assistant/ask \
  -H "Content-Type: application/json" \
  -d "{\"question\":\"Summarize the document\"}"
```

## Build Container Image Using Jib

```bash
mvn clean package
mvn jib:dockerBuild
```

## Run Entire Stack

```bash
docker compose up -d
```

## Future Enhancements

- Persistent conversational memory
- Asynchronous document ingestion
- Authentication and authorization
- Multi-tenant knowledge bases
- Document-level access control
- OCR for scanned documents
- Hybrid search
- Reranking
- Streaming responses
- AI evaluation
- Prompt injection protection
- Document lifecycle management
- Redis caching
- Kafka-based ingestion pipeline
- Grafana dashboards
- CI/CD pipeline
