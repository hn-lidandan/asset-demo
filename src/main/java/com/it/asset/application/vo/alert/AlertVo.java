package com.it.asset.application.vo.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.com.it.permission.masking.PermissionField;

import java.util.Date;

@Data
@Schema(description = "告警列表")
public class AlertVo {

    @Schema(description = "id")
    private String id;

    @Schema(description = "严重程度")
    private String severity;

    @Schema(description = "告警名称")
    private String alertName;

    @Schema(description = "告警标识")
    private String fingerprint;

    @Schema(description = "告警类型")
    private String alertType;

    @Schema(description = "告警对象")
    private String alertObject;

    @Schema(description = "告警状态(CLOSED、TO_BE_CLOSED)")
    private String alertStatus;

//    @Schema(description = "区域分组 gdzd、jdzd、hlw")
//    private String areaGroup;

    @Schema(description = "网络区域")
    private String localArea;

    @Schema(description = "处置人名称")
    private String responder;

    @Schema(description = "持续时间(分钟)")
    private int duration;

    @Schema(description = "业务资源类型")
    private String assetType;

    @Schema(description = "节点ID")
    private String nodeId;

    @Schema(description = "节点名称")
    private String nodeName;

    @Schema(description = "告警时间")
    private Date createTime;

    @Schema(description = "更新时间")
    private Date updateTime;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "部门ID")
    private String deptId;

    @PermissionField("phone")
    @Schema(description = "手机号")
    private String phone;

    @PermissionField("email")
    @Schema(description = "邮箱")
    private String email;


}
