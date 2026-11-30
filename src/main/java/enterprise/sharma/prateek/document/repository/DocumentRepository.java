package enterprise.sharma.prateek.document.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import enterprise.sharma.prateek.document.entity.DocumentEntity;

public interface DocumentRepository extends JpaRepository<DocumentEntity, UUID> {

	Optional<DocumentEntity> findByChecksum(String checksum);

}
