package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 告警对象搜索 DTO
 * 用于根据关键字模糊搜索告警对象
 *
 * @author system
 * @date 2025-11-04
 */
@Data
@Schema(description = "告警对象搜索请求")
public class AlertObjectSearchDTO {

    @Schema(description = "搜索关键字（支）")
    @NotBlank(message = "搜索关键字不能为空")
    private String keyword;

    @Schema(description = "资产类型")
    private String assetType;

    @Schema(description = "节点ID")
    private String nodeId;

    @Schema(description = "告警开始时间")
    private Date startTime;

    @Schema(description = "告警结束时间")
    private Date endTime;


}

