package com.it.asset.application.vo.alert;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;


@Data
@Schema(description = "告警详情")
public class AlertDetailVo {

    @Schema(description = "告警ID")
    private String id;

    @Schema(description = "告警严重级别(high,medium,low)")
    private String severity;

    @Schema(description = "告警实例")
    private String instance;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "当前值")
    private Double currentValue;

    @Schema(description = "持续时间(分钟)")
    private int duration;

    @Schema(description = "告警状态(CLOSED、TO_BE_CLOSED)")
    private String alertStatus;

    @Schema(description = "首次告警时间")
    private Date createTime;

    @Schema(description = "告警规则名称")
    private String alertRule;

//    @Schema(description = "告警来源")
//    private String alertOrigin;

    @Schema(description = "节点ID")
    private String nodeId;

    @Schema(description = "节点名称")
    private String nodeName;

    @Schema(description = "告警类型")
    private String alertType;

    /** 资源所属网络区域 1内网2外网3互联网 */
    @Schema(description = "local_area")
    private String localArea;

    @Schema(description = "处置建议")
    private String suggestions;
}
