package enterprise.sharma.prateek.rag.service;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import enterprise.sharma.prateek.rag.dto.AskResponse;
import enterprise.sharma.prateek.rag.dto.SourceReference;
import enterprise.sharma.prateek.rag.prompt.RagPromptBuilder;
import enterprise.sharma.prateek.rag.retrieval.DocumentRetrievalService;

@Service
public class RagService {

	private final ChatClient chatClient;

	private final DocumentRetrievalService retrievalService;

	private final RagPromptBuilder promptBuilder;

	public RagService(ChatClient.Builder chatClientBuilder, DocumentRetrievalService retrievalService,
			RagPromptBuilder promptBuilder) {

		this.chatClient = chatClientBuilder.build();

		this.retrievalService = retrievalService;

		this.promptBuilder = promptBuilder;

	}

	public AskResponse ask(String question) {

		List<Document> documents = retrievalService.retrieve(question);

		if (documents.isEmpty()) {

			return new AskResponse(question, "I could not find sufficient information "
					+ "in the uploaded documents to answer " + "this question.", List.of());

		}

		String context = promptBuilder.buildContext(documents);

		String answer = generateAnswer(question, context);

		List<SourceReference> sources = buildSources(documents);

		return new AskResponse(question, answer, sources);

	}

	private String generateAnswer(String question, String context) {

		return chatClient.prompt().system(promptBuilder.systemPrompt()).user(userPrompt(question, context)).call()
				.content();

	}

	private String userPrompt(String question, String context) {

		return """
				RETRIEVED DOCUMENT CONTEXT:

				%s

				USER QUESTION:

				%s

				Answer the question based on the retrieved
				context above.
				""".formatted(context, question);

	}

	private List<SourceReference> buildSources(List<Document> documents) {

		return documents.stream().map(document -> {

			Map<String, Object> metadata = document.getMetadata();

			return new SourceReference(String.valueOf(metadata.get("documentId")),
					String.valueOf(metadata.get("fileName")), toInteger(metadata.get("chunkIndex")),
					createExcerpt(document.getText()));

		}).toList();

	}

	private Integer toInteger(Object value) {

		if (value == null) {
			return null;
		}

		return Integer.valueOf(value.toString());

	}

	private String createExcerpt(String content) {

		if (content == null) {
			return "";
		}

		if (content.length() <= 300) {
			return content;
		}

		return content.substring(0, 300) + "...";

	}

}
