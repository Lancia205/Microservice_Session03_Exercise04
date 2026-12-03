package com.example.bai4.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Lỗi dữ liệu đầu vào
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseError> handleValidation(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));

        return buildError(HttpStatus.BAD_REQUEST, message);
    }

    // Lỗi nghiệp vụ đơn hàng
    @ExceptionHandler(InvalidOrderException.class)
    public ResponseEntity<ApiResponseError> handleInvalidOrder(
            InvalidOrderException ex) {

        return buildError(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // Không tìm thấy đơn hàng
    @ExceptionHandler(java.util.NoSuchElementException.class)
    public ResponseEntity<ApiResponseError> handleNotFound(
            java.util.NoSuchElementException ex) {

        return buildError(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // Lỗi lưu database
    @ExceptionHandler(OrderPersistenceException.class)
    public ResponseEntity<ApiResponseError> handlePersistence(
            OrderPersistenceException ex) {

        return buildError(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ex.getMessage()
        );
    }

    // Cấu trúc lỗi chung
    private ResponseEntity<ApiResponseError> buildError(
            HttpStatus status, String message) {

        ApiResponseError error = ApiResponseError.builder()
                .timestamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .build();

        return ResponseEntity.status(status).body(error);
    }
}
