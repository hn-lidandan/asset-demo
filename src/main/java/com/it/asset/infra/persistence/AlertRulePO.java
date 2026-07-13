package com.it.asset.infra.persistence;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

/**
 * 告警规则表 public.alert_rule
 */
@Getter
@Setter
@TableName("alert_rule")
public class AlertRulePO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键 */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 规则名称 */
    @TableField("rule_name")
    private String ruleName;

    /** 监测类型：日志、指标、健康度 */
    @TableField("monitor_type")
    private String monitorType;

    /** 监测指标 */
    @TableField("monitor_metric")
    private String monitorMetric;

    /** 检测内容 */
    @TableField("monitor_content")
    private String monitorContent;

    /** 监控对象类型 */
    @TableField("asset_type")
    private String assetType;

    /** 状态(启用、停用) */
    @TableField("status")
    private String status;

    /** 单位id */
    @TableField("node_id")
    private String nodeId;

    /** 单位名称 */
    @TableField("node_name")
    private String nodeName;

    /** 创建时间 */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /** 更新时间 */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /** 创建人名称 */
    @TableField("creator")
    private String creator;

    /** 创建人ID */
    @TableField("creator_id")
    private String creatorId;

    /** 租户id */
    @TableField("tenant_id")
    private String tenantId;

    /** 部门id */
    @TableField("dept_id")
    private String deptId;
}

