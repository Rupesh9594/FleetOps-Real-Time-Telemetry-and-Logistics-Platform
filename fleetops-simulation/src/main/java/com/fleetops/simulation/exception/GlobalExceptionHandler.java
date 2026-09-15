package com.fleetops.simulation.exception;

import com.fleetops.simulation.dto.common.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationException(
            MethodArgumentNotValidException exception) {

        logger.warn("Validation failed for incoming request");

        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error -> {
                    logger.warn(
                            "Validation error - field: {}, message: {}",
                            error.getField(),
                            error.getDefaultMessage()
                    );

                    errors.put(
                            error.getField(),
                            error.getDefaultMessage()
                    );
                });

        ApiResponse<Map<String, String>> response =
                new ApiResponse<>(
                        false,
                        "Validation failed",
                        errors
                );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    @ExceptionHandler(TruckNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleTruckNotFoundException(
            TruckNotFoundException exception) {

        logger.warn(
                "Truck not found: {}",
                exception.getMessage()
        );

        ApiResponse<String> response =
                new ApiResponse<>(
                        false,
                        exception.getMessage(),
                        null
                );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler(TelemetryNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleTelemetryNotFoundException(
            TelemetryNotFoundException exception) {

        logger.warn(
                "Telemetry not found: {}",
                exception.getMessage()
        );

        ApiResponse<String> response =
                new ApiResponse<>(
                        false,
                        exception.getMessage(),
                        null
                );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<String>> handleIllegalArgumentException(
            IllegalArgumentException exception) {

        logger.warn(
                "Business validation error: {}",
                exception.getMessage()
        );

        ApiResponse<String> response =
                new ApiResponse<>(
                        false,
                        exception.getMessage(),
                        null
                );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }
}