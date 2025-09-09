package com.ejemplo.security_jwt.model.dto;

import ch.qos.logback.core.spi.ErrorCodes;
import lombok.Builder;
import org.springframework.http.HttpStatus;

import java.util.Map;

@Builder
public class ErrorResponseDto {

    private HttpStatus httpStatus;
    private String message;
    private Map<?,?> errors;
}
