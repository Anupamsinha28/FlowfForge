package com.flowforge.common.exception;

import com.flowforge.common.enums.ErrorCode;
import org.springframework.http.HttpStatus;

public class ValidationException extends BusinessException {

    public ValidationException(ErrorCode errorCode, String message) {
        super(errorCode, HttpStatus.BAD_REQUEST, message);
    }
}