package enterprise.sharma.prateek.document.service;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import enterprise.sharma.prateek.common.exception.DuplicateResourceException;
import enterprise.sharma.prateek.common.exception.ResourceNotFoundException;
import enterprise.sharma.prateek.common.util.ChecksumUtil;
import enterprise.sharma.prateek.document.FileStorageService;
import enterprise.sharma.prateek.document.dto.DocumentResponse;
import enterprise.sharma.prateek.document.entity.DocumentEntity;
import enterprise.sharma.prateek.document.repository.DocumentRepository;
import enterprise.sharma.prateek.ingestion.service.DocumentIngestionService;
import enterprise.sharma.prateek.ingestion.service.VectorCleanupService;

@Service
public class DocumentService {

	private final DocumentRepository documentRepository;

	private final FileStorageService fileStorageService;

	private final ChecksumUtil checksumUtil;

	private final DocumentIngestionService ingestionService;

	private final VectorCleanupService vectorCleanupService;

	public DocumentService(DocumentRepository documentRepository, FileStorageService fileStorageService,
			ChecksumUtil checksumUtil, DocumentIngestionService ingestionService,
			VectorCleanupService vectorCleanupService) {

		this.documentRepository = documentRepository;
		this.fileStorageService = fileStorageService;
		this.checksumUtil = checksumUtil;
		this.ingestionService = ingestionService;
		this.vectorCleanupService = vectorCleanupService;

	}

	public DocumentResponse upload(MultipartFile file) {

		validateFile(file);

		String checksum = checksumUtil.calculate(file);

		if (documentRepository.findByChecksum(checksum).isPresent()) {

			throw new DuplicateResourceException("This document has already been uploaded");

		}

		UUID documentId = UUID.randomUUID();

		String storedFileName;

		try {

			storedFileName = fileStorageService.store(documentId, file);

		} catch (IOException ex) {

			throw new IllegalStateException("Unable to store document", ex);

		}

		DocumentEntity entity = new DocumentEntity(documentId, storedFileName, file.getOriginalFilename(),
				file.getContentType(), file.getSize(), checksum);

		documentRepository.save(entity);

		try {

			ingestionService.ingest(entity);

		} catch (Exception ex) {

			entity.markFailed("Document ingestion failed");

			documentRepository.save(entity);

		}

		return toResponse(entity);
	}

	@Transactional(readOnly = true)
	public List<DocumentResponse> getAll() {

		return documentRepository.findAll().stream().map(this::toResponse).toList();

	}

	@Transactional(readOnly = true)
	public DocumentResponse getById(UUID id) {

		DocumentEntity entity = documentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Document not found: " + id));

		return toResponse(entity);

	}

	@Transactional
	public void delete(UUID id) {

		DocumentEntity entity = documentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Document not found: " + id));

		vectorCleanupService.deleteByDocumentId(id);

		documentRepository.delete(entity);

		try {

			fileStorageService.delete(entity.getFileName());

		} catch (IOException ex) {

			throw new IllegalStateException("Unable to delete stored file", ex);

		}

	}

	private void validateFile(MultipartFile file) {

		if (file == null || file.isEmpty()) {

			throw new IllegalArgumentException("Uploaded file is empty");

		}

		String originalFileName = file.getOriginalFilename();

		if (originalFileName == null) {

			throw new IllegalArgumentException("File name is required");

		}

		String extension = originalFileName.substring(originalFileName.lastIndexOf('.') + 1).toLowerCase();

		List<String> allowedExtensions = List.of("pdf", "docx", "txt", "md", "html");

		if (!allowedExtensions.contains(extension)) {

			throw new IllegalArgumentException("Unsupported file type");

		}

		if (file.getSize() > 50 * 1024 * 1024) {

			throw new IllegalArgumentException("File exceeds the 50 MB limit");

		}

	}

	private DocumentResponse toResponse(DocumentEntity entity) {

		return new DocumentResponse(entity.getId(), entity.getOriginalFileName(), entity.getContentType(),
				entity.getFileSize(), entity.getStatus(), entity.getChunkCount(), entity.getErrorMessage(),
				entity.getUploadedAt(), entity.getProcessedAt());

	}

}
