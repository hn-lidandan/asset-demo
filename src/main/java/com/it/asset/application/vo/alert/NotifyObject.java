package com.it.asset.application.vo.alert;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "角色")
public class NotifyObject {

    @Schema(description = "对象ID")
    private String id;

    @Schema(description = "对象名称")
    private String name;

}
