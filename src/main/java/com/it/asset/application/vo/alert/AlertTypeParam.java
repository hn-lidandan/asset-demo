package com.it.asset.application.vo.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "告警类型")
public class AlertTypeParam {

    @Schema(description = "告警类型")
    private  String assetType;

    @Schema(description = "描述")
    private  String description;
}
