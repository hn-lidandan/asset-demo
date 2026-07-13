package com.it.asset.application.vo.alert;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "告警处理参数")
public class AlertHandleParam {

    @Schema(description = "通知对象类型: 角色、人员")
    private String notifyObjectType;

    @Schema(description = "通知对象列表")
    private List<String> notifyObjects;

    @Schema(description = "告警ID")
    private String alertId;

    @Schema(description = "所属节点ID")
    private String nodeId;

    @Schema(description = "通知模版")
    private String  notifyTemplateId;

//    @Schema(description = "告警描述")
//    private String description;
//
//    @Schema(description = "开始时间")
//    private Date createTime;
//
//    @Schema(description = "资源类型")
//    private String assetType;

//    @Schema(description = "监测类型:(指标、日志、健康度)")
//    private String monitorType;
//
//    @Schema(description = "告警对象")
//    private String alertObject;
//
//    @Schema(description = "监测指标")
//    private String metric;


}
