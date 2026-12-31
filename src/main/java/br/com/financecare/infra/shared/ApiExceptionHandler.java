package br.com.financecare.infra.shared;

import br.com.financecare.api.domain.exceptions.BusinessException;
import br.com.financecare.api.domain.exceptions.ConflictException;
import br.com.financecare.api.domain.exceptions.InvalidCsvException;
import br.com.financecare.api.domain.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class ApiExceptionHandler {

    private final ApiResponseBuilder apiResponseBuilder;

    // Generic Exception

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGenericException(Exception e) {
        return apiResponseBuilder.buildInternalServerError(e);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        return apiResponseBuilder.buildValidationError(e);
    }

    // Domain Exceptions

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> handleBusinessException(BusinessException e) {
        return apiResponseBuilder.buildBusinessError(e);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> handleNotFoundException(NotFoundException e) {
        return apiResponseBuilder.buildNotFoundError(e);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<?> handleConflictException(ConflictException e) {
        return apiResponseBuilder.buildConflictError(e);
    }

    @ExceptionHandler(InvalidCsvException.class)
    public ResponseEntity<?> handleInvalidCsvException(InvalidCsvException e) {
        return apiResponseBuilder.buildInvalidCsvError(e);
    }
}
