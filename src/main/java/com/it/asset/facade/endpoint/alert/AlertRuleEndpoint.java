package com.it.asset.facade.endpoint.alert;


import com.it.asset.application.dto.alert.AlertRuleQueryDto;
import com.it.asset.application.service.alert.AlertRuleService;
import com.it.asset.application.vo.alert.AlertPageVo;
import com.it.asset.application.vo.alert.AlertRuleDetailVo;
import com.it.asset.application.vo.alert.AlertRuleVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "告警规则管理", description = "告警规则管理")
@RequestMapping("/alert-rule")
public class AlertRuleEndpoint {

    @Resource
    private AlertRuleService alertRuleService;

    @Operation(summary = "规则列表", description = "规则列表")
    @PostMapping("/queries")
    public AlertPageVo<AlertRuleVo> ruleList(@RequestBody @Valid AlertRuleQueryDto alertRuleDto) {

        return alertRuleService.ruleList(alertRuleDto);
    }

    // 根据规则ID 获取规则详情 + 通知配置
    @Operation(summary = "获取规则详情", description = "获取规则详情")
    @GetMapping("/{id}")
    public AlertRuleDetailVo ruleDetail(@PathVariable("id") @NotNull String id) {

        return alertRuleService.ruleDetail(id);
    }



}
