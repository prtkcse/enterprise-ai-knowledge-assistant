package enterprise.sharma.prateek.ingestion.chunker;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class TextChunker {

	private static final int CHUNK_SIZE = 1000;
	private static final int OVERLAP = 150;

	public List<String> chunk(String text) {

		if (text == null || text.isBlank()) {
			return List.of();
		}

		List<String> chunks = new ArrayList<>();

		int start = 0;

		while (start < text.length()) {

			int end = Math.min(start + CHUNK_SIZE, text.length());

			if (end < text.length()) {

				int paragraphBoundary = text.lastIndexOf("\n\n", end);

				if (paragraphBoundary > start + CHUNK_SIZE / 2) {
					end = paragraphBoundary;
				} else {

					int sentenceBoundary = text.lastIndexOf(". ", end);

					if (sentenceBoundary > start + CHUNK_SIZE / 2) {
						end = sentenceBoundary + 1;
					}

				}

			}

			String chunk = text.substring(start, end).trim();

			if (!chunk.isEmpty()) {
				chunks.add(chunk);
			}

			if (end >= text.length()) {
				break;
			}

			int nextStart = Math.max(end - OVERLAP, start + 1);

			start = nextStart;

		}

		return chunks;

	}

}
