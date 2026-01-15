package com.example.Comment.exception.handler;

import com.example.Comment.exception.custom.BadRequestException;
import com.example.Comment.exception.custom.ResourceNotFoundException;
import com.example.Comment.exception.dto.ErrorResponse;
import com.example.Comment.exception.dto.FieldError;
import com.example.Comment.exception.dto.ValidationError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler( BadRequestException.class)
    public ResponseEntity<ErrorResponse> responseEntity(BadRequestException badRequestException,
                                                        HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ErrorResponse(
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.name(),
                        badRequestException.getMessage(),
                        request.getRequestURI()
                )
        );
    }

    @ExceptionHandler( ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> responseEntity (ResourceNotFoundException rs,
                                                         HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        HttpStatus.NOT_FOUND.name(),
                        rs.getMessage(),
                        request.getRequestURI()
                )
        );
    }

    @ExceptionHandler( MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationError> validationErrorResponseEntity(MethodArgumentNotValidException ex){
        List<FieldError> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> new FieldError(e.getField(), e.getDefaultMessage()))
                .toList();
        return ResponseEntity.badRequest().body(new ValidationError(HttpStatus.BAD_REQUEST.value(), errors));
    }
}
