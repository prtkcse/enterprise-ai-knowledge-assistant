package enterprise.sharma.prateek.config;

import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StorageConfiguration {

	@Bean
	public Path uploadDirectory(@Value("${app.storage.upload-dir}") String uploadDir) {

		return Path.of(uploadDir).toAbsolutePath().normalize();

	}

}
