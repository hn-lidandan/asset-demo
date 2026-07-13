package com.it.asset.domain.enums;

import lombok.Getter;

/**
 * 告警状态
 */
@Getter
public enum AlertState implements BaseEnum {

//    TO_BE_ASSIGNMENT("TO_BE_ASSIGNED", "待指派"),
//    TO_BE_PROCESSED("TO_BE_PROCESSED", "待处理"),
//    IN_PROGRESS("IN_PROGRESS", "处理中"),
    TO_BE_CLOSED("TO_BE_CLOSED", "待关闭"),
    CLOSED("CLOSED", "已关闭");

    private String code;
    private String desc;

    AlertState(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    @Override
    public String getDictName() {
        return "alert_state";
    }
}
