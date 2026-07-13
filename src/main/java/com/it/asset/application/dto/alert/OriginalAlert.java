package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "原始告警")
public class OriginalAlert {

    @Schema(description = "ID")
    private String id;

    @Schema(description = "告警时间")
    private Date alertTime;

    @Schema(description = "严重程度")
    private String severity;

//    @Schema(description = "当前值")
//    private Double currentValue;

    @Schema(description = "当前值描述")
    private String description;

    @Schema(description = "阈值")
    private Double threshold;

    @Schema(description = "持续时间(分钟)")
    private int duration;


}
