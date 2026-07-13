package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.util.Date;

@Data
@Schema(description = "告警查询Dto")
public class AlertQueryDto {


    @Schema(description = "每页条数")
    @NotNull(message = "limit不能为空")
    private int limit;

    @Schema(description = "偏移量")
    @NotNull(message = "offset不能为空")
    private Integer offset;

    @Schema(description = "告警开始时间")
    private Date startTime;

    @Schema(description = "告警结束时间")
    private Date endTime;

    @Schema(description = "已关闭状态(CLOSED)")
    private String status;

    @Schema(description = "告警严重级别(high,medium,low)")
    private String alertSeverity;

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


    @Schema(description = "告警时间排序(desc/asc)", defaultValue = "desc")
    private String sort = "desc";


}
