package com.it.asset.application.dto.alert;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 单个告警项
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "单个告警项")
@JsonIgnoreProperties(ignoreUnknown = true)
public class AlertItem {
    
    private String status;
    
    private AlertLabel labels;
    
    private Annotation annotations;
    
    private String startsAt;
    
    private String endsAt;
    
    private String generatorURL;
    
    private String fingerprint;
}

