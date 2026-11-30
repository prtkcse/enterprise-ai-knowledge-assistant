package enterprise.sharma.prateek.rag.dto;

import java.util.List;

public record AskResponse(

		String question,

		String answer,

		List<SourceReference> sources

) {

}
