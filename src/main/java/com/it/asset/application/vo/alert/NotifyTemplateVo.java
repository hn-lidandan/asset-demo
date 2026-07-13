package com.it.asset.application.vo.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "通知模板")
public class NotifyTemplateVo {

    @Schema(description = "模板ID")
    private String id;
    @Schema(description = "模版名称")
    private String name;

}