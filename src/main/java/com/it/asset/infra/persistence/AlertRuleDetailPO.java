package com.it.asset.infra.persistence;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

/**
 * 告警规则详情表 public.alert_rule_detail
 */
@Getter
@Setter
@TableName("alert_rule_detail")
public class AlertRuleDetailPO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键 */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 规则名称 */
    @TableField("rule_name")
    private String ruleName;

    /** 规则表ID（与告警规则表关联） */
    @TableField("rule_id")
    private String ruleId;

    /** 监测类型：日志、指标、健康度 */
    @TableField("monitor_type")
    private String monitorType;

    /** 监测指标 */
    @TableField("monitor_metric")
    private String monitorMetric;

    /** 监控对象类型 */
    @TableField("asset_type")
    private String assetType;

    /** 告警级别 */
    @TableField("severity")
    private String severity;

    /** 监测时间范围（分钟） */
    @TableField("time_range")
    private Integer timeRange;

    /** 阈值（支持小数，如CPU使用率85.5%） */
    @TableField("threshold")
    private Double threshold;

    /** 运算符（>、<、=） */
    @TableField("symbol")
    private String symbol;

    /** 频率 */
    @TableField("frequency")
    private Integer frequency;

    /** 处置建议 */
    @TableField("suggestions")
    private String suggestions;

    /** 单位id */
    @TableField("node_id")
    private String nodeId;

    @TableField("node_name")
    private String nodeName;

    /** 创建时间 */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /** 更新时间 */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /** 租户id */
    @TableField("tenant_id")
    private String tenantId;

    /** 部门id */
    @TableField("dept_id")
    private String deptId;
}

