package io.msmsm0320.deoldam.common.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException ex) {
        ErrorCode code = ex.getErrorCode();

        ErrorResponse response = ErrorResponse.builder()
            .status(code.getStatus().value())
            .code(code.name())
            .message(ex.getMessage())   // customMessage 지원
            .timestamp(LocalDateTime.now())
            .build();

        return ResponseEntity.status(code.getStatus()).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex) {

        ErrorResponse response = ErrorResponse.builder()
            .status(ErrorCode.INTERNAL_ERROR.getStatus().value())
            .code(ErrorCode.INTERNAL_ERROR.name())
            .message(ErrorCode.INTERNAL_ERROR.getMessage())
            .timestamp(LocalDateTime.now())
            .build();

        return ResponseEntity.status(ErrorCode.INTERNAL_ERROR.getStatus()).body(response);
    }
}
