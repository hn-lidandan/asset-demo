package com.it.asset.application.dto.alert;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author sean
 * @description:
 * @Date 2021/8/17 14:17
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "annotation对象")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Annotation {

    @JsonProperty("current_value")
    private String currentValue;
    private String description;
    private String summary;
}
