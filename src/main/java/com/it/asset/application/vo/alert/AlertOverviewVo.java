package com.it.asset.application.vo.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


@Data
@Schema(description = "告警概览")
public class AlertOverviewVo {

    @Schema(description = "未关闭高危告警")
    private long highRisk;

    @Schema(description = "未关闭中危告警")
    private long mediumRisk;

    @Schema(description = "未关闭低危告警")
    private long lowRisk;

    @Schema(description = "已关闭告警")
    private long closed;
}
