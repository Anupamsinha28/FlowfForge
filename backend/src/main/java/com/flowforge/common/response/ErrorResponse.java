package com.flowforge.common.response;

import com.flowforge.common.enums.ErrorCode;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class ErrorResponse {

    private final boolean success;

    private final ErrorCode errorCode;

    private final String message;

    private final LocalDateTime timestamp;

    private final List<ValidationError> errors;
}
