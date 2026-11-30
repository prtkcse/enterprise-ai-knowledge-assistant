package enterprise.sharma.prateek.document;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileStorageService {

	private final Path uploadDirectory;

	public FileStorageService(Path uploadDirectory) {
		this.uploadDirectory = uploadDirectory;
	}

	public String store(UUID documentId, MultipartFile file) throws IOException {

		Files.createDirectories(uploadDirectory);

		String extension = getExtension(file.getOriginalFilename());

		String storedFileName = documentId + extension;

		Path destination = uploadDirectory.resolve(storedFileName).normalize();

		if (!destination.startsWith(uploadDirectory)) {
			throw new IllegalArgumentException("Invalid file storage path");
		}

		Files.copy(file.getInputStream(), destination);

		return storedFileName;

	}

	public Path getPath(String fileName) {

		Path path = uploadDirectory.resolve(fileName).normalize();

		if (!path.startsWith(uploadDirectory)) {
			throw new IllegalArgumentException("Invalid file path");
		}

		return path;

	}

	public void delete(String fileName) throws IOException {

		Files.deleteIfExists(getPath(fileName));

	}

	private String getExtension(String fileName) {

		if (fileName == null || !fileName.contains(".")) {
			return "";
		}

		return fileName.substring(fileName.lastIndexOf("."));

	}

}
