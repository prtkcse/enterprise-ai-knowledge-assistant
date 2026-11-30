package enterprise.sharma.prateek.document.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import enterprise.sharma.prateek.document.entity.DocumentStatus;

public record DocumentResponse(

		UUID id,

		String originalFileName,

		String contentType,

		Long fileSize,

		DocumentStatus status,

		Integer chunkCount,

		String errorMessage,

		LocalDateTime uploadedAt,

		LocalDateTime processedAt

) {

}
