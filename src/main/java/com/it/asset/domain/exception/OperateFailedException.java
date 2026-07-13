package com.it.asset.domain.exception;



/**
 * 操作失败异常
 *
 * @author huangxingbo
 **/
public class OperateFailedException extends BaseException {
    public OperateFailedException(String message) {
        super(HttpStatus.FAILED_PRECONDITION, new ErrorDetail(null, message));
    }

    public OperateFailedException() {
        this("操作失败");
    }
}
