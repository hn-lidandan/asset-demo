package com.it.asset.application.dto.alert;


import lombok.Data;

@Data
public class AlertRuleParam {

    private String ruleDetailId;
    private String alertRule;
    private String description;
    private String monitorType;
    private String monitorMetric;
    private String metricName;
    private String suggestions;
    private Double threshold;
    private String symbol;
    private Integer timeRange;
    private boolean isSkip = false;
    private Double currentValue;
}
