package com.flowforge.common.exception;

import com.flowforge.common.enums.ErrorCode;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class BusinessException extends RuntimeException {

    private final ErrorCode errorCode;
    private final HttpStatus httpStatus;

    protected BusinessException(
            ErrorCode errorCode,
            HttpStatus httpStatus,
            String message) {

        super(message);
        this.errorCode = errorCode;
        this.httpStatus = httpStatus;
    }
}