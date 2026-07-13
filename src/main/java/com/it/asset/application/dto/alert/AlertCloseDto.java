package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "告警关闭Dto")
public class AlertCloseDto {

    @Schema(description = "告警ID集")
    @NotEmpty(message = "告警ID集不能为空")
    private List<String> ids;

    @Schema(description = "备注")
    private String remark;
}
