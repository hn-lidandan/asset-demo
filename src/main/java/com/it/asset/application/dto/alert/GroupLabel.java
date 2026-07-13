package com.it.asset.application.dto.alert;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "group label对象")
@JsonIgnoreProperties(ignoreUnknown = true)
public class GroupLabel {
    private String alertname;
}
