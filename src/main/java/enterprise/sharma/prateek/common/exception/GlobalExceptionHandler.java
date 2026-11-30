package enterprise.sharma.prateek.common.exception;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MultipartException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
	private static final Logger errorLogger = LoggerFactory.getLogger("ERROR_LOGGER");

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
		
		log.error("ResourceNotFoundException "+ex);
		errorLogger.error("ResourceNotFoundException "+ex);

		return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);

	}

	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ApiError> handleConflict(DuplicateResourceException ex, HttpServletRequest request) {
		
		log.error("DuplicateResourceException "+ex);
		errorLogger.error("DuplicateResourceException "+ex);


		return buildResponse(HttpStatus.CONFLICT, ex.getMessage(), request);

	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiError> handleBadRequest(IllegalArgumentException ex, HttpServletRequest request) {
		
		log.error("IllegalArgumentException "+ex);
		errorLogger.error("IllegalArgumentException "+ex);


		return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request);

	}

	@ExceptionHandler(MultipartException.class)
	public ResponseEntity<ApiError> handleMultipart(MultipartException ex, HttpServletRequest request) {
		
		log.error("MultipartException "+ex);
		errorLogger.error("MultipartException "+ex);


		return buildResponse(HttpStatus.BAD_REQUEST, "Invalid multipart request", request);

	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGeneric(Exception ex, HttpServletRequest request) {
		
		log.error("Exception "+ex);
		errorLogger.error("Exception "+ex);


		return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected internal error occurred", request);

	}

	private ResponseEntity<ApiError> buildResponse(HttpStatus status, String message, HttpServletRequest request) {

		ApiError error = new ApiError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message,
				request.getRequestURI());

		return ResponseEntity.status(status).body(error);

	}

}
