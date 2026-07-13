package com.it.asset.application.dto.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "通知")
public class AlertNoticeDetailCfg {

    @Schema(description = "告警通知ID")
    private String id;

    @Schema(description = "严重程度")
    private String severity;

    @Schema(description = "通知对象类型:角色、人员")
    private String notifyObjectType;

//    @Schema(description = "通知角色")
//    private List<String> noticeRoles;

    @Schema(description = "通知对象")
    private List<String> noticeObject;

    @Schema(description = "通知模板")
    private String noticeTemplate;

}
