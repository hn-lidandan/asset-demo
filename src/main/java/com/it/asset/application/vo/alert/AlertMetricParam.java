package com.it.asset.application.vo.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "指标")
public class AlertMetricParam {

    @Schema(description = "指标")
    private  String metric;

    @Schema(description = "描述")
    private  String metricName;
}
