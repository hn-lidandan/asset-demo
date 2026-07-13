package com.it.asset.application.dto.alert;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;


@Data
@Schema(description = "告警处置请求DTO")
public class AlertOverviewDto {


    @Schema(description = "告警开始时间")
    private Date startTime;

    @Schema(description = "告警结束时间")
    private Date endTime;

    @Schema(description = "告警对象")
    private String alertObject;

    @Schema(description = "告警类型")
    private String assetType;

//    @Schema(description = "区域分组 gdzd、jdzd、hlw")
//    private String areaGroup;

    @Schema(description = "网络区域")
    private String localArea;

    @Schema(description = "节点ID")
    private String nodeId;


}
