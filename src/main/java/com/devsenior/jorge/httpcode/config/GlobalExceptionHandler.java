package com.devsenior.jorge.httpcode.config;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.devsenior.jorge.httpcode.dto.ApiErrorResponse;
import com.devsenior.jorge.httpcode.exception.AlreadyExistException;
import com.devsenior.jorge.httpcode.exception.EmailAlreadyExistException;
import com.devsenior.jorge.httpcode.exception.MissingValuesException;
import com.devsenior.jorge.httpcode.exception.UserNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse<List<String>>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception,
            HttpServletRequest request) {

        var messages = exception.getAllErrors().stream()
                .map(e -> e.getDefaultMessage())
                .toList();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiErrorResponse<List<String>>(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST,
                        messages,
                        request.getRequestURI()));
    }

    @ExceptionHandler(EmailAlreadyExistException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleEmailAlreadyExistException(
            EmailAlreadyExistException exception,
            HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiErrorResponse<String>(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST,
                        "El correo ya esxiste en la lista de usuarios",
                        request.getRequestURI()));
    }

    // @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse<String>> handleException(
            Exception exception,
            HttpServletRequest request) {
        return ResponseEntity.internalServerError()
                .body(new ApiErrorResponse<String>(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST,
                        exception.getMessage(),
                        request.getRequestURI()));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleUserNotFoundException(
            UserNotFoundException exception,
            HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiErrorResponse<String>(
                        LocalDateTime.now(),
                        HttpStatus.NOT_FOUND,
                        exception.getMessage(),
                        request.getRequestURI()));
    }

    @ExceptionHandler(MissingValuesException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleMissingValuesException(
            MissingValuesException exception,
            HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiErrorResponse<String>(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST,
                        exception.getMessage(),
                        request.getRequestURI()));
    }

    @ExceptionHandler(AlreadyExistException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleAlreadyExistException(
            AlreadyExistException exception,
            HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiErrorResponse<String>(
                        LocalDateTime.now(),
                        HttpStatus.CONFLICT,
                        exception.getMessage(),
                        request.getRequestURI()));
    }

}
