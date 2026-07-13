package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

@Data
@Schema(description = "告警规则查询Dto")
public class AlertRuleQueryDto {

    @Schema(description = "每页条数")
    @NotNull(message = "limit不能为空")
    private int limit;

    @Schema(description = "偏移量")
    @NotNull(message = "offset不能为空")
    private Integer offset;

    @Schema(description = "规则名称")
    private String ruleName;

    @Schema(description = "状态")
    private String status;

}
