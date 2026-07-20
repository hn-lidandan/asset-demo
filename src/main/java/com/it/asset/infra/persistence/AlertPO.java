package com.it.asset.infra.persistence;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;
import org.com.it.permission.masking.PermissionField;

import java.io.Serializable;
import java.util.Date;

/**
 * 告警信息表 public.alert
 */
@Getter
@Setter
@TableName("alert")
public class AlertPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键 */
    @TableId(value = "id", type = IdType.INPUT)
    private String id;

    /** 告警名称 */
    @TableField("alert_name")
    private String alertName;

    /** 告警标识（指纹） */
    @TableField("fingerprint")
    private String fingerprint;

    /** 告警类型 */
    @TableField("asset_type")
    private String assetType;

    /** 告警对象 */
    @TableField("alert_object")
    private String alertObject;

    /** 告警对象ID */
    @TableField("alert_object_id")
    private String alertObjectId;

    /** 监测类型：日志、指标、健康度 */
    @TableField("monitor_type")
    private String monitorType;

    /** 监测指标 */
    @TableField("monitor_metric")
    private String monitorMetric;

    /** 创建时间 */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /** 更新时间 */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /** 节点id */
    @TableField("node_id")
    private String nodeId;

    @TableField("node_name")
    private String nodeName;

    /** 告警级别 */
    @TableField("severity")
    private String severity;

    /** 当前值（支持任意精度小数） */
    @TableField("current_value")
    private Double currentValue;

    /** 描述 */
    @TableField("description")
    private String description;

    /** 告警规则 */
    @TableField("alert_rule")
    private String alertRule;

    /** 区域分组 */
    @TableField("area_group")
    private String areaGroup;

    /** 资源所属网络区域 1内网2外网3互联网 */
    @TableField("local_area")
    private Integer localArea;

    /** 告警状态 */
    @TableField("alert_status")
    private String alertStatus;

    /** 告警开始时间 */
    @TableField("starts_at")
    private Date startsAt;

    /** 告警结束时间 */
    @TableField("ends_at")
    private Date endsAt;

    /** 告警次数 */
    @TableField("repeat_times")
    private Integer repeatTimes;

    /** 告警通知时间 */
    @TableField("notify_time")
    private Date notifyTime;

    /** 处置责任人姓名 */
    @TableField("responder")
    private String responder;

    /** 处置负责人id */
    @TableField("responder_id")
    private String responderId;

    /** 手机号 */
    @TableField("phone")
    private String phone;

    /** 邮箱 */
    @TableField("email")
    private String email;

    /** 租户id */
    @TableField("tenant_id")
    private String tenantId;

    /** 部门id */
    @TableField("dept_id")
    private String deptId;

}
