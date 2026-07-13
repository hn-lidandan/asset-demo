package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "VMAlert告警规则数据模型")
public class VmalertRuleGroup {

    @Schema(description = "规则组名称")
    private String name;

    @Schema(description = "规则集")
    private List<VmAlertRuleData>  rules;
}
