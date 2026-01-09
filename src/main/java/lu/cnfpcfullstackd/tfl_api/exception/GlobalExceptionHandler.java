package lu.cnfpcfullstackd.tfl_api.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import lu.cnfpcfullstackd.tfl_api.dto.error.ErrorResponseDTO;

@ControllerAdvice
public class GlobalExceptionHandler {
        // Handle ResourceNotFoundException → 404 Not Found
        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ErrorResponseDTO> handleResourceNotFound(
                        ResourceNotFoundException ex) {
                ErrorResponseDTO error = new ErrorResponseDTO(
                                HttpStatus.NOT_FOUND.value(), // 404
                                ex.getMessage());
                return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
        }

        // Handle all other RuntimeExceptions → 500 Internal Server Error
        @ExceptionHandler(RuntimeException.class)
        public ResponseEntity<ErrorResponseDTO> handleRuntimeException(
                        RuntimeException ex) {
                ErrorResponseDTO error = new ErrorResponseDTO(
                                HttpStatus.INTERNAL_SERVER_ERROR.value(), // 500
                                ex.getMessage());
                return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        // Handle Duplicate Resource Exception -> 409 conflict
        @ExceptionHandler(DuplicateResourceException.class)
        public ResponseEntity<ErrorResponseDTO> handleDuplicateResourceException(
                        DuplicateResourceException ex) {
                ErrorResponseDTO error = new ErrorResponseDTO(
                                HttpStatus.CONFLICT.value(),
                                ex.getMessage());
                return new ResponseEntity<>(error, HttpStatus.CONFLICT);
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ErrorResponseDTO> handleValidationExceptions(
                        MethodArgumentNotValidException ex) {

                Map<String, String> errors = new HashMap<>();

                // Extract all field errors
                ex.getBindingResult().getAllErrors().forEach((error) -> {
                        String fieldName = ((FieldError) error).getField();
                        String errorMessage = error.getDefaultMessage();
                        errors.put(fieldName, errorMessage);
                });

                ErrorResponseDTO response = new ErrorResponseDTO(
                                HttpStatus.BAD_REQUEST.value(),
                                "Validation failed",
                                errors);

                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

}
