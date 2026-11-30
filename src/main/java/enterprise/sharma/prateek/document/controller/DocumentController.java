package enterprise.sharma.prateek.document.controller;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import enterprise.sharma.prateek.document.dto.DocumentResponse;
import enterprise.sharma.prateek.document.service.DocumentService;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentController {

	private static final Logger log = LoggerFactory.getLogger(DocumentController.class);

	private final DocumentService documentService;

	public DocumentController(DocumentService documentService) {
		this.documentService = documentService;
	}

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<DocumentResponse> upload(@RequestParam("file") MultipartFile file) {

		log.info("Request received : " + file.getOriginalFilename());

		DocumentResponse response = documentService.upload(file);

		log.info("Response sent : " + response);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);

	}

	@GetMapping
	public ResponseEntity<List<DocumentResponse>> getAll() {

		log.info("getAll request received : ");

		return ResponseEntity.ok(documentService.getAll());

	}

	@GetMapping("/{id}")
	public ResponseEntity<DocumentResponse> getById(@PathVariable UUID id) {

		log.info("getById request received with ID : " + id);

		return ResponseEntity.ok(documentService.getById(id));

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable UUID id) {

		log.info("delete request received with ID : " + id);

		documentService.delete(id);

		return ResponseEntity.noContent().build();

	}

}
