package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "告警规则操作Dto")
public class AlertOperateDto {

    @Schema(description = "规则ID集")
    private List<String>  ids;

    @Schema(description = "操作类型(启用/停用)")
    private String  operateType;
}
