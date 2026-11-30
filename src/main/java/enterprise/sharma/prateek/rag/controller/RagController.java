package enterprise.sharma.prateek.rag.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import enterprise.sharma.prateek.rag.dto.AskRequest;
import enterprise.sharma.prateek.rag.dto.AskResponse;
import enterprise.sharma.prateek.rag.service.RagService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/assistant")
public class RagController {

	private final RagService ragService;

	public RagController(RagService ragService) {
		this.ragService = ragService;
	}

	@PostMapping("/ask")
	public ResponseEntity<AskResponse> ask(@Valid @RequestBody AskRequest request) {

		AskResponse response = ragService.ask(request.question());

		return ResponseEntity.ok(response);

	}

}
