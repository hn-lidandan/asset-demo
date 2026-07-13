package com.it.asset.domain.exception;

import lombok.Getter;

@Getter
public class BaseException extends RuntimeException {
    private final HttpStatus status;
    private final ErrorDetail errorDetail;

    public BaseException(HttpStatus status, ErrorDetail errorDetail) {
        super(errorDetail == null ? null : errorDetail.getMessage());
        this.status = status;
        this.errorDetail = errorDetail;
    }
}
