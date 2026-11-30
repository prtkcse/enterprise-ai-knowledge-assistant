package enterprise.sharma.prateek.rag.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AskRequest(

		@NotBlank(message = "Question cannot be empty")

		@Size(max = 5000)

		String question

) {

}
