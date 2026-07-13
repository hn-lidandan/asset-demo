package com.it.asset.application.dto.alert;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "规则")
public class AlertRuleDetailCfg {

    @Schema(description = "规则详情表ID")
    private String id;

    @Schema(description = "监测时间范围(分钟)")
    private int timeRange;

    @Schema(description = "运算符")
    private String symbol;

    @Schema(description = "阈值")
    private Double threshold;

    @Schema(description = "频率")
    private int frequency;

    @Schema(description = "严重级别(high,medium,low)")
    private String severity;

}
