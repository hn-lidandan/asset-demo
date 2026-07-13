package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Data
@Schema(description = "原始告警查询Dto")
public class OriginalAlertDto {

    @Schema(description = "每页条数")
    @NotNull(message = "limit不能为空")
    private int limit;

    @Schema(description = "偏移量")
    @NotNull(message = "offset不能为空")
    private Integer offset;

    @Schema(description = "告警ID")
    @NotBlank(message = "告警ID不能为空")
    private String alertId;
}
