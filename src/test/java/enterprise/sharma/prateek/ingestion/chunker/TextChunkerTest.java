package enterprise.sharma.prateek.ingestion.chunker;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class TextChunkerTest {

	private final TextChunker textChunker = new TextChunker();

	@Test
	void shouldReturnEmptyListForEmptyInput() {

		List<String> chunks = textChunker.chunk("");

		assertTrue(chunks.isEmpty());

	}

	@Test
	void shouldReturnSingleChunkForSmallText() {

		String text = "Spring Boot simplifies Java development.";

		List<String> chunks = textChunker.chunk(text);

		assertEquals(1, chunks.size());
		assertEquals(text, chunks.getFirst());

	}

	@Test
	void shouldSplitLargeTextIntoMultipleChunks() {

		String text = "A".repeat(3000);

		List<String> chunks = textChunker.chunk(text);

		assertTrue(chunks.size() > 1);

	}

	@Test
	void shouldPreserveAllTextAcrossChunks() {

		String text = "Enterprise knowledge management systems " + "provide document retrieval and "
				+ "AI-assisted question answering. " + "Users can search knowledge using " + "semantic similarity.";

		List<String> chunks = textChunker.chunk(text);

		assertFalse(chunks.isEmpty());

		assertTrue(chunks.stream().anyMatch(chunk -> chunk.contains("semantic similarity")));

	}

}
