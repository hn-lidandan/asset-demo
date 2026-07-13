package com.it.asset.application.vo.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "告警规则")
public class AlertRuleVo {

    @Schema(description = "规则ID")
    private String id;

    @Schema(description = "规则名称")
    private String name;

    @Schema(description = "监测类型")
    private String monitorType;

    @Schema(description = "监测内容")
    private String monitorContent;

    @Schema(description = "告警类型")
    private String assetType;

    @Schema(description = "更新时间")
    private Date updateTime;

    @Schema(description = "更新人")
    private String updater;

    @Schema(description = "更新人ID")
    private String updaterId;

    @Schema(description = "状态")
    private String status;


}
