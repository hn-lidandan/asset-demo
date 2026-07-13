package com.it.asset.domain.exception;

import lombok.Getter;

@Getter
public enum HttpStatus {
    FAILED_PRECONDITION(412);

    private final int code;

    HttpStatus(int code) {
        this.code = code;
    }
}
