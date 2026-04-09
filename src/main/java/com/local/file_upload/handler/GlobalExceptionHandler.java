package com.local.file_upload.handler;

import com.local.file_upload.Exception.FileNotFoundException;
import com.local.file_upload.Exception.FileTransferException;
import com.local.file_upload.Exception.RequestValidationException;
import com.local.file_upload.dto.ErrorResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGenericExceptions(Exception exception, HttpServletRequest request) {

        ErrorResponseDto errorResponseDto = new ErrorResponseDto(HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage(),
                Instant.now() , request.getRequestURI());

        return new ResponseEntity<>(errorResponseDto, errorResponseDto.getHttpStatus());
    }


    @ExceptionHandler(FileTransferException.class)
    public ResponseEntity<ErrorResponseDto> handleFileTransferException(Exception exception, HttpServletRequest request) {

        ErrorResponseDto errorResponseDto = new ErrorResponseDto(HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage(),
                Instant.now() , request.getRequestURI());

        return new ResponseEntity<>(errorResponseDto, errorResponseDto.getHttpStatus());
    }

    @ExceptionHandler(FileNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleFileNotFoundException(Exception exception, HttpServletRequest request) {

        ErrorResponseDto errorResponseDto = new ErrorResponseDto(HttpStatus.NOT_FOUND, exception.getMessage(),
                Instant.now() , request.getRequestURI());

        return new ResponseEntity<>(errorResponseDto, errorResponseDto.getHttpStatus());
    }

    @ExceptionHandler(RequestValidationException.class)
    public ResponseEntity<ErrorResponseDto> handleRequestValidation(Exception exception, HttpServletRequest request) {

        ErrorResponseDto errorResponseDto = new ErrorResponseDto(HttpStatus.BAD_REQUEST, exception.getMessage(),
                Instant.now() , request.getRequestURI());

        return new ResponseEntity<>(errorResponseDto, errorResponseDto.getHttpStatus());
    }
}
