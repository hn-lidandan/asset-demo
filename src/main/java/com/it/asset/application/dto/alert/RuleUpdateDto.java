package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "告警规则更新Dto")
public class RuleUpdateDto {

    // @Schema(description = "规则ID")
    // private String id;

    @Schema(description = "规则名称")
    private String name;

    @Schema(description = "监测类型:(指标、日志、健康度)")
    private String monitorType;

    @Schema(description = "告警类型")
    private String assetType;

    @Schema(description = "指标")
    private String metric;

//    @Schema(description = "状态(启用/停用)")
//    private String status;

    @Schema(description = "建议")
    private String suggestions;

    @Schema(description = "告警规则")
    private List<AlertRuleCfg> ruleCfgs;

//    @Schema(description = "通知规则")
//    private List<AlertNoticeCfg> noticeCfgs;



}
