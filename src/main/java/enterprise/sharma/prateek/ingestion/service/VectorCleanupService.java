package enterprise.sharma.prateek.ingestion.service;

import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class VectorCleanupService {

	private final JdbcTemplate jdbcTemplate;

	public VectorCleanupService(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public void deleteByDocumentId(UUID documentId) {

		jdbcTemplate.update("""
				DELETE FROM vector_store
				WHERE metadata ->> 'documentId' = ?
				""", documentId.toString());

	}

}
