package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Data
@Schema(description = "告警规则Dto")
public class AlertRuleDto {

    @NotBlank(message = "规则名称不能为空")
    @Schema(description = "规则名称")
    private String name;

    @NotBlank(message = "监测类型不能为空")
    @Schema(description = "监测类型:(指标、日志、健康度)")
    private String monitorType;

    @NotBlank(message = "告警类型不能为空")
    @Schema(description = "告警类型")
    private String assetType;

    @NotBlank(message = "指标不能为空")
    @Schema(description = "指标")
    private String metric;

    @Schema(description = "建议")
    private String suggestions;

    @Schema(description = "告警规则")
    private List<AlertRuleCfg> ruleCfgs;

//    @Schema(description = "通知规则")
//    private List<AlertNoticeCfg> noticeCfgs;



}
