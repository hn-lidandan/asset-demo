package com.it.asset.application.dto.alert;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@Schema(description = "规则")
public class AlertRuleCfg {

    @NotNull(message = "监测时间范围不能为空")
    @Schema(description = "监测时间范围(分钟)")
    private int timeRange;

    @NotBlank(message = "运算符不能为空")
    @Schema(description = "运算符")
    private String symbol;

    @NotNull(message = "阈值不能为空")
    @Schema(description = "阈值")
    private Double threshold;

    @NotNull(message = "频率不能为空")
    @Schema(description = "频率")
    private int frequency;

    @NotBlank(message = "严重级别不能为空")
    @Schema(description = "严重级别(high,medium,low)")
    private String severity;

}
