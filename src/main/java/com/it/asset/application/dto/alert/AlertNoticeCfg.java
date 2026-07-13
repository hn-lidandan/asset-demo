package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Data
@Schema(description = "通知")
public class AlertNoticeCfg {

    @NotBlank(message = "严重级别不能为空")
    @Schema(description = "严重程度")
    private String severity;

    @NotBlank(message = "通知对象类型不能为空")
    @Schema(description = "通知对象类型:角色、人员")
    private String notifyObjectType;

//    @Schema(description = "通知角色")
//    private List<String> noticeRoles;

    @Schema(description = "通知对象")
    private List<String> noticeObject;

    @NotBlank(message = "通知模板不能为空")
    @Schema(description = "通知模板")
    private String noticeTemplate;

}
