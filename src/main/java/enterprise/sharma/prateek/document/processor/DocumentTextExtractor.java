package enterprise.sharma.prateek.document.processor;

import java.io.InputStream;
import java.nio.file.Path;

import org.apache.tika.Tika;
import org.springframework.stereotype.Component;

@Component
public class DocumentTextExtractor {

	private final Tika tika = new Tika();

	public String extract(Path path) {
		try (InputStream inputStream = java.nio.file.Files.newInputStream(path)) {

			String text = tika.parseToString(inputStream);

			if (text == null || text.isBlank()) {

				throw new IllegalArgumentException("Document contains no extractable text");

			}

			return normalize(text);

		} catch (Exception ex) {

			throw new IllegalStateException("Unable to extract document text", ex);

		}
	}

	private String normalize(String text) {

		return text.replace("\r\n", "\n").replaceAll("[\\t ]+", " ").replaceAll("\\n{3,}", "\n\n").trim();

	}

}
