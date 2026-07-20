package com.it.asset.facade.endpoint.alert;


import com.it.asset.application.dto.alert.AlertQueryDto;
import com.it.asset.application.service.alert.AlertService;
import com.it.asset.application.vo.alert.AlertDetailVo;
import com.it.asset.application.vo.alert.AlertPageVo;
import com.it.asset.application.vo.alert.AlertVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.com.it.permission.scene.PermissionScene;
import org.com.it.permission.scene.PermissionScenes;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "告警管理", description = "告警管理")
@RequestMapping("/alert")
public class AlertEndpoint {

    @Resource
    private AlertService alertService;

    @Operation(summary = "告警列表", description = "告警列表")
    @PostMapping
    @PermissionScene(PermissionScenes.QUERY)
    public AlertPageVo<AlertVo> alertList(@RequestBody @Valid AlertQueryDto queryDto) {
        // 调用服务
        return alertService.getAlertLise(queryDto);
    }


    @Operation(summary = "告警详情", description = "根据告警ID获取告警详情")
    @GetMapping("/{id}/detail")
    public AlertDetailVo alertDetail(@PathVariable("id") @NotNull String id) {
        // 调用服务
        return alertService.getAlertDetail(id);
    }


}
