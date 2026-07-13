package com.it.asset.application.vo.alert;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.it.asset.application.dto.alert.AlertRuleDetailCfg;

import java.util.List;

@Data
@Schema(description = "告警规则详情实体")
public class AlertRuleDetailVo {

    @Schema(description = "规则名称")
    private String name;

    @Schema(description = "监测类型:(指标、日志、健康度)")
    private String monitorType;

    @Schema(description = "告警类型")
    private String assetType;

    @Schema(description = "指标")
    private String metric;

    @Schema(description = "指标名称")
    private String metricName;

    @Schema(description = "建议")
    private String suggestions;

    @Schema(description = "告警规则")
    private List<AlertRuleDetailCfg> ruleCfgs;
//
//    @Schema(description = "通知规则")
//    private List<AlertNoticeDetailCfg> noticeCfgs;


}
