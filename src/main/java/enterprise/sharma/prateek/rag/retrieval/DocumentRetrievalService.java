package enterprise.sharma.prateek.rag.retrieval;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DocumentRetrievalService {

	private final VectorStore vectorStore;

	private final int topK;

	private final double similarityThreshold;

	public DocumentRetrievalService(VectorStore vectorStore,

			@Value("${app.rag.top-k:5}") int topK,

			@Value("${app.rag.similarity-threshold:0.70}") double similarityThreshold) {

		this.vectorStore = vectorStore;
		this.topK = topK;
		this.similarityThreshold = similarityThreshold;

	}

	public List<Document> retrieve(String query) {

		SearchRequest searchRequest = SearchRequest.builder().query(query).topK(topK)
				.similarityThreshold(similarityThreshold).build();

		return vectorStore.similaritySearch(searchRequest);

	}

}
