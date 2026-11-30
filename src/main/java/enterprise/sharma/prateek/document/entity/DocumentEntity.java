package enterprise.sharma.prateek.document.entity;

import java.time.LocalDateTime;
import java.util.UUID;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "documents")
public class DocumentEntity {

	@Id
	private UUID id;

	@Column(nullable = false)
	private String fileName;

	@Column(nullable = false)
	private String originalFileName;

	private String contentType;

	private Long fileSize;

	@Column(length = 64)
	private String checksum;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private DocumentStatus status;

	private Integer chunkCount;

	@Column(columnDefinition = "TEXT")
	private String errorMessage;

	private LocalDateTime uploadedAt;

	private LocalDateTime processedAt;

	protected DocumentEntity() {
	}

	public DocumentEntity(UUID id, String fileName, String originalFileName, String contentType, Long fileSize,
			String checksum) {

		this.id = id;
		this.fileName = fileName;
		this.originalFileName = originalFileName;
		this.contentType = contentType;
		this.fileSize = fileSize;
		this.checksum = checksum;

		this.status = DocumentStatus.UPLOADED;
		this.chunkCount = 0;
		this.uploadedAt = LocalDateTime.now();

	}

	public void markProcessing() {
		this.status = DocumentStatus.PROCESSING;
	}

	public void markCompleted(int chunkCount) {

		this.status = DocumentStatus.COMPLETED;
		this.chunkCount = chunkCount;
		this.processedAt = LocalDateTime.now();

	}

	public void markFailed(String errorMessage) {

		this.status = DocumentStatus.FAILED;
		this.errorMessage = errorMessage;

	}

	public UUID getId() {
		return id;
	}

	public String getFileName() {
		return fileName;
	}

	public String getOriginalFileName() {
		return originalFileName;
	}

	public String getContentType() {
		return contentType;
	}

	public Long getFileSize() {
		return fileSize;
	}

	public String getChecksum() {
		return checksum;
	}

	public DocumentStatus getStatus() {
		return status;
	}

	public Integer getChunkCount() {
		return chunkCount;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public LocalDateTime getUploadedAt() {
		return uploadedAt;
	}

	public LocalDateTime getProcessedAt() {
		return processedAt;
	}

}
