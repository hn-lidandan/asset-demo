package com.it.asset.infra.persistence;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

/**
 * 原始告警表 public.alert_record
 */
@Getter
@Setter
@TableName("alert_record")
public class AlertRecordPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键 */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 告警ID（与告警信息表关联） */
    @TableField("alert_id")
    private String alertId;

    /** 单位id */
    @TableField("node_id")
    private String nodeId;

    @TableField("node_name")
    private String nodeName;

    /** 告警对象 */
    @TableField("alert_object")
    private String alertObject;

    /** 告警对象ID */
    @TableField("alert_object_id")
    private String alertObjectId;

    /** 告警对象类型 */
    @TableField("asset_type")
    private String assetType;

    /** 告警原文 */
    @TableField("alert_message")
    private String alertMessage;

    /** 原始日志 */
    @TableField("raw_log")
    private String rawLog;

    /** 告警规则 */
    @TableField("alert_rule")
    private String alertRule;

    /** 监测类型：日志、指标、健康度 */
    @TableField("monitor_type")
    private String monitorType;

    /** 监测指标 */
    @TableField("monitor_metric")
    private String monitorMetric;

    /** 严重程度 */
    @TableField("severity")
    private String severity;

    /** 当前值（支持小数） */
    @TableField("current_value")
    private Double currentValue;

    /** 阈值（支持小数） */
    @TableField("threshold")
    private Double threshold;

    /** 告警标识（指纹） */
    @TableField("fingerprint")
    private String fingerprint;

    /** 资源所属网络区域 1内网2外网3互联网 */
    @TableField("local_area")
    private Integer localArea;

    /** 处置建议 */
    @TableField("suggestions")
    private String suggestions;

    /** 告警开始时间 */
    @TableField("starts_at")
    private Date startsAt;

    /** 告警结束时间 */
    @TableField("ends_at")
    private Date endsAt;

    /** 登表时间 */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /** 租户id */
    @TableField("tenant_id")
    private String tenantId;

    /** 部门id */
    @TableField("dept_id")
    private String deptId;
}
