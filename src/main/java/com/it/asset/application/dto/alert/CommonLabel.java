package com.it.asset.application.dto.alert;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "commonLabels对象")
@JsonIgnoreProperties(ignoreUnknown = true)
public class CommonLabel {

    private String alertgroup;

    private String alertname;

    @JsonProperty("alert_type")
    private String alertType;

    @JsonProperty("asset_type")
    private String assetType;

    private String cluster;

    private String job;

    private String metric;

    @JsonProperty("org_id")
    private String orgId;

    private String severity;

    @JsonProperty("object_type")
    private String objectType;

    private String device;

    private String fstype;

    private String mountpoint;
}
