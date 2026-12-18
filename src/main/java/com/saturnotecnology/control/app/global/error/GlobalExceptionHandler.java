package com.saturnotecnology.control.app.global.error;

import com.saturnotecnology.control.app.global.response.ApiError;
import com.saturnotecnology.control.app.global.response.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Void>> handleApp(AppException ex){
        ApiError error = new ApiError(ex.getCode(),ex.getMessage(),null);
        return ResponseEntity.status(ex.getStatus()).body(ApiResponse.fail(error));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex){
        Map<String,String> details = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(f-> details.put(f.getField(),f.getDefaultMessage()));
        ApiError error = new ApiError("VALIDATION_ERROR","Datos Invalidos.",details);
        return ResponseEntity.badRequest().body(ApiResponse.fail(error));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataIntegrity(DataIntegrityViolationException ex){
        ApiError error = new ApiError("DATA_INTEGRITY_ERROR","No se pudo guardar por una restricción de datos.",null);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponse.fail(error));
    }
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataAccess(DataAccessException ex){
        log.error(ex.getMessage());
        ApiError error = new ApiError("DATABASE_ERROR","Base de datos no disponible.",null);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.fail(error));
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUnexpected(Exception ex){
        log.error("Error inesperado: ",ex);
        ApiError error = new ApiError("INTERNAL_ERROR","Ocurrió un error inesperado",null);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.fail(error));
    }
}
