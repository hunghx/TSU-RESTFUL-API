package com.example.api.exception;

import com.example.api.dto.response.DataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler { // xử lý ngoại lệ tập trung
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<DataResponse<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getFieldErrors().forEach(err->{
            errors.put(err.getField(),err.getDefaultMessage()); // firstname , not blank
        });
        DataResponse<Object> response = DataResponse.<Object>builder()
                .success(false)
                .message("Bad Request")
                .data(null)
                .error(errors)
                .timestamp(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST); // 400
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<DataResponse<?>> handleNotFoundException(NotFoundException ex) {
        DataResponse<Object> response = DataResponse.<Object>builder()
                .success(false)
                .message("NOT FOUND")
                .data(null)
                .error(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND); // 404
    }
}
