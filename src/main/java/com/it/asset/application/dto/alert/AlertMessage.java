package com.it.asset.application.dto.alert;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "告警接收告警消息对象")
@JsonIgnoreProperties(ignoreUnknown = true)
public class AlertMessage {
    private String receiver;

    private String status;

    private List<AlertItem> alerts;

    private GroupLabel groupLabels;

    private CommonLabel commonLabels;

    private Annotation commonAnnotations;

    private String externalURL;

    private String version;

    private String groupKey;

    private Integer truncatedAlerts;
}

