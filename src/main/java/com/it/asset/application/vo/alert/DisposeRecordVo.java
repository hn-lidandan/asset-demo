package com.it.asset.application.vo.alert;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "处置记录")
public class DisposeRecordVo {

    @Schema(description = "告警时间")
    private String alertTime;

    @Schema(description = "处置记录集")
    private List<DisposeVo> disposeList;
}
