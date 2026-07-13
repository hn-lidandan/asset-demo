package com.it.asset.application.vo.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

@Data
@Schema(description = "资源类型")
public class ResourcesVo {

    @Schema(description = "告警类型")
    private Map<String,Object> resourceList;

    @Schema(description = "多层级节点")
    private Map<String,Object> nodeList;
}
