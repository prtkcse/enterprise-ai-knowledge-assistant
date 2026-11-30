package enterprise.sharma.prateek.ingestion.service;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import enterprise.sharma.prateek.document.FileStorageService;
import enterprise.sharma.prateek.document.entity.DocumentEntity;
import enterprise.sharma.prateek.document.processor.DocumentTextExtractor;
import enterprise.sharma.prateek.document.repository.DocumentRepository;
import enterprise.sharma.prateek.ingestion.chunker.TextChunker;

@Service
public class DocumentIngestionService {

	private static final Logger log = LoggerFactory.getLogger(DocumentIngestionService.class);
	private static final Logger errorLogger = LoggerFactory.getLogger("ERROR_LOGGER");

	private final DocumentTextExtractor textExtractor;

	private final TextChunker textChunker;

	private final FileStorageService fileStorageService;

	private final VectorStore vectorStore;

	private final DocumentRepository documentRepository;

	public DocumentIngestionService(DocumentTextExtractor textExtractor, TextChunker textChunker,
			FileStorageService fileStorageService, VectorStore vectorStore, DocumentRepository documentRepository) {

		this.textExtractor = textExtractor;
		this.textChunker = textChunker;
		this.fileStorageService = fileStorageService;
		this.vectorStore = vectorStore;
		this.documentRepository = documentRepository;

	}

	public void ingest(DocumentEntity entity) {

		try {
			
			log.info("Method called ingest with entity : "+entity.getOriginalFileName());

			entity.markProcessing();
			documentRepository.save(entity);

			Path filePath = fileStorageService.getPath(entity.getFileName());

			String extractedText = textExtractor.extract(filePath);

			List<String> chunks = textChunker.chunk(extractedText);

			if (chunks.isEmpty()) {

				throw new IllegalStateException("No text chunks were generated");

			}

			List<Document> documents = createVectorDocuments(entity, chunks);

			/*
			 * Spring AI handles embedding generation and vector insertion.
			 */
			vectorStore.add(documents);

			entity.markCompleted(chunks.size());

			documentRepository.save(entity);

		} catch (Exception ex) {
			
			log.error("Exception : "+ex);
			errorLogger.error("Exception : "+ex);

		}

	}

	private List<Document> createVectorDocuments(DocumentEntity entity, List<String> chunks) {

		List<Document> documents = new ArrayList<>();

		for (int i = 0; i < chunks.size(); i++) {

			Map<String, Object> metadata = new HashMap<>();

			metadata.put("documentId", entity.getId().toString());

			metadata.put("fileName", entity.getOriginalFileName());

			metadata.put("chunkIndex", i);

			metadata.put("source", entity.getOriginalFileName());

			Document document = new Document(chunks.get(i), metadata);

			documents.add(document);

		}

		return documents;

	}

}
