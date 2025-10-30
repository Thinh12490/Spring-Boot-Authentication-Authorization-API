package com.thinh.demo.exception;

import com.thinh.demo.dto.response.ApiResponse;
import jakarta.validation.ConstraintViolation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {
    private static final String MIN_ATTRIBUTE = "min";
    private static final String MAX_ATTRIBUTE = "max";

    @ExceptionHandler(value=Exception.class)
    ResponseEntity<ApiResponse<Void>> handleException(){
        ApiResponse<Void> apiResponse = new ApiResponse<>();

        apiResponse.setMessage(ErrorCode.UNCATEGORIZED_EXCEPTION.getMessage());
        apiResponse.setCode(ErrorCode.UNCATEGORIZED_EXCEPTION.getCode());
        return ResponseEntity
                .status(ErrorCode.UNCATEGORIZED_EXCEPTION.getHttpStatus())
                .body(apiResponse);
    }

    @ExceptionHandler(value=RuntimeException.class)
    ResponseEntity<ApiResponse<Void>> handlingRuntimeException(RuntimeException e){
        ApiResponse<Void> apiResponse = new ApiResponse<>();

        apiResponse.setMessage(e.getMessage());
        apiResponse.setCode(ErrorCode.RUNTIME_EXCEPTION.getCode());
        return ResponseEntity.badRequest().body(apiResponse);
    }

    @ExceptionHandler(value=AppException.class)
    ResponseEntity<ApiResponse<Void>> handlingAppException(AppException e){
        ApiResponse<Void> apiResponse = new ApiResponse<>();

        apiResponse.setMessage(e.getMessage());
        apiResponse.setCode(e.getErrorCode().getCode());
        return ResponseEntity
                .status(e.getErrorCode().getHttpStatus())
                .body(apiResponse);
    }

    @ExceptionHandler(value = AccessDeniedException.class)
    ResponseEntity<ApiResponse<Void>> handlingAccessDeniedException(){
        ApiResponse<Void> apiResponse = new ApiResponse<>();

        apiResponse.setMessage(ErrorCode.UNAUTHORIZED.getMessage());
        apiResponse.setCode(ErrorCode.UNAUTHORIZED.getCode());
        return ResponseEntity
                .status(ErrorCode.UNAUTHORIZED.getHttpStatus())
                .body(apiResponse);
    }

    @ExceptionHandler(value= MethodArgumentNotValidException.class)
    ResponseEntity<ArrayList<ApiResponse<Void>>> handlingMethodArgumentNotValidException(MethodArgumentNotValidException e){
        return ResponseEntity.badRequest().body(e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> {
                    ErrorCode errorCode;
                    ConstraintViolation<?> constraintViolation = err.unwrap(ConstraintViolation.class);
                    var attributes = constraintViolation
                            .getConstraintDescriptor()
                            .getAttributes();

                    try {
                        errorCode = ErrorCode.valueOf(err.getDefaultMessage());
                    } catch (IllegalArgumentException illegalArgumentException) {
                        errorCode = ErrorCode.INVALID_KEY;
                    }

                    return ApiResponse.<Void>builder()
                            .code(errorCode.getCode())
                            .message(err.getField() + ": " + mapAttribute(errorCode.getMessage(), attributes))
                            .build();
                })
                .sorted(Comparator.comparing(ApiResponse::getCode))
                .collect(Collectors.toCollection(ArrayList::new))
        );
    }

    private String mapAttribute(String message, Map<String, Object> attributes){
        String minValue = String.valueOf(attributes.get(MIN_ATTRIBUTE));

        return message.replace("{" + MIN_ATTRIBUTE + "}", minValue);
    }
}
