package in.tajdar.ims.exception;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import in.tajdar.ims.security.JwtAuthFilter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import in.tajdar.ims.dto.ApiError;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex){
		return buildResponse(HttpStatus.NOT_FOUND, "Not Found",ex.getMessage(), null);
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiError> handleBadRequest(IllegalArgumentException ex){
		return buildResponse(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage(), null);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex){
		Map<String, String> errors = new HashMap<>();
		for (FieldError error: ex.getBindingResult().getFieldErrors()) {
			errors.put(error.getField(), error.getDefaultMessage());
		}
		return buildResponse(
				HttpStatus.BAD_REQUEST,
				"validation failed",
				"One or more fields are invalid",
				errors);
	}
	
	private ResponseEntity<ApiError> buildResponse(
            HttpStatus status,
            String error,
            String message,
            Map<String, String> fieldErrors
    ) {
        ApiError body = new ApiError(
                status.value(),
                error,
                message,
                Instant.now(),
                fieldErrors
        );
        return ResponseEntity.status(status).body(body);
    }
}
