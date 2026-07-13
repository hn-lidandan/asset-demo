package com.it.asset.application.dto.alert;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * VMAlert 告警规则数据模型
 * 用于 FreeMarker 模板渲染
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "VMAlert告警规则数据")
public class VmAlertRuleData {

    @Schema(description = "告警名称")
    private String alert;

    @Schema(description = "PromQL表达式")
    private String expr;

    @Schema(description = "持续时间(如: 5m, 10m)")
    private String duration;

    @Schema(description = "告警级别(warning/critical/info)")
    private String level;

    @Schema(description = "监测类型：日志、指标、健康度")
    private String monitorType;

    @Schema(description = "监控指标")
    private String metric;

    @Schema(description = "监控指标名称")
    private String metricName;

    @Schema(description = "规则ID")
    private String ruleId;

    @Schema(description = "资产类型")
    private String assetType;

    @Schema(description = "告警摘要")
    private String summary;

    @Schema(description = "告警描述")
    private String description;
}

