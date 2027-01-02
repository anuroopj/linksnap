
package com.linksnap.linksnap.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Handles application exceptions globally.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles requests for short links that do not exist.
     */
    @ExceptionHandler(LinkNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleLinkNotFound(
            LinkNotFoundException exception) {

        return createErrorResponse(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );
    }

    /**
     * Handles duplicate custom short codes.
     */
    @ExceptionHandler(LinkCodeAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateCode(
            LinkCodeAlreadyExistsException exception) {

        return createErrorResponse(
                HttpStatus.CONFLICT,
                exception.getMessage()
        );
    }

    /**
     * Handles invalid request data.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(fieldError ->
                errors.put(
                        fieldError.getField(),
                        fieldError.getDefaultMessage()
                )
        );

        return ResponseEntity.badRequest().body(errors);
    }

    /**
     * Handles unexpected application errors.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneralException(
            Exception exception) {

        return createErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred."
        );
    }

    /**
     * Creates a consistent error response.
     */
    private ResponseEntity<Map<String, String>> createErrorResponse(
            HttpStatus status,
            String message) {

        Map<String, String> error = new HashMap<>();
        error.put("error", message);

        return ResponseEntity.status(status).body(error);
    }
}
