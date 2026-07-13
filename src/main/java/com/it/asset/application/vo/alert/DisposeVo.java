package com.it.asset.application.vo.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "处置实体")
public class DisposeVo {

    @Schema(description = "操作名称")
    private String name;

    @Schema(description = "操作人姓名")
    private String creator;

    @Schema(description = "操作人ID")
    private String creatorId;

//    @Schema(description = "指派处置人或被移交人")
//    private String assignee;

    @Schema(description = "操作时间")
    private String createTime;

    @Schema(description = "备注")
    private String remark;
}
