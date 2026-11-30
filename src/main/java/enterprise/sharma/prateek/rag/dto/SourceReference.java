package enterprise.sharma.prateek.rag.dto;

public record SourceReference(

		String documentId,

		String fileName,

		Integer chunkIndex,

		String excerpt

) {

}
