package com.it.asset.application.service.alert.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.it.asset.application.dto.alert.AlertQueryDto;
import com.it.asset.application.service.alert.AlertService;
import com.it.asset.application.vo.alert.AlertDetailVo;
import com.it.asset.application.vo.alert.AlertPageVo;
import com.it.asset.application.vo.alert.AlertVo;
import com.it.asset.infra.persistence.AlertMapper;
import com.it.asset.infra.persistence.AlertPO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.com.it.permission.context.DataPermissionSceneHolder;
import org.com.it.permission.context.PermissionContextHolder;
import org.com.it.permission.exception.PermissionDeniedException;
import org.com.it.permission.masking.FieldPolicyMatcher;
import org.com.it.permission.masking.MaskRules;
import org.com.it.permission.model.FieldPolicy;
import org.com.it.permission.model.PermissionContext;
import org.com.it.permission.model.PermissionType;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@Slf4j
public class AlertServiceImpl implements AlertService {

    @Resource
    private AlertMapper alertMapper;

    @Override
    public AlertPageVo<AlertVo> getAlertLise(AlertQueryDto queryDto) {

        PermissionContext context = PermissionContextHolder.require();
        log.info("当前用户权限上下文为：{}",context);
        String alertSeverity = queryDto.getAlertSeverity();
        String alertObject = queryDto.getAlertObject();
        String alertStatus = StringUtils.isNotBlank(queryDto.getStatus()) ? queryDto.getStatus() : "";

        // 构建查询条件
        LambdaQueryWrapper<AlertPO> lqw = new LambdaQueryWrapper<AlertPO>()
                .eq(StringUtils.isNotBlank(alertSeverity), AlertPO::getSeverity, alertSeverity)
                .eq(StringUtils.isNotBlank(alertStatus), AlertPO::getAlertStatus, alertStatus)
                .eq(StringUtils.isNotBlank(alertObject), AlertPO::getAlertObject, alertObject);

        switch (queryDto.getSort()) {
            case "desc":
                lqw.orderByDesc(AlertPO::getCreateTime);
                break;
            case "asc":
                lqw.orderByAsc(AlertPO::getCreateTime);
                break;
            default:
                break;
        }

        int limit = queryDto.getLimit();
        int offset = queryDto.getOffset();
        // 分页查询
        long size = limit > 0 ? limit : 10;
        long current = (offset >= 0 && size > 0) ? (offset / size) + 1 : 1;
        Page<AlertPO> page = new Page<>(current, size);
        //查表
        Page<AlertPO> alertPOPage = alertMapper.selectPage(page, lqw);
        List<AlertPO> records = alertPOPage.getRecords();

        // 空结果快速返回
        if (records.isEmpty()) {
            AlertPageVo<AlertVo> emptyResult = new AlertPageVo<>();
            emptyResult.setTotal(0);
            emptyResult.setItems(new ArrayList<>());
            return emptyResult;
        }

        AlertPageVo<AlertVo> alertPageVo = new AlertPageVo<>();
        List<AlertVo> alertVos = new ArrayList<>();
        for (AlertPO alertPO : records) {
            AlertVo alertVo = new AlertVo();
            alertVo.setId(alertPO.getId());
            alertVo.setSeverity(alertPO.getSeverity());
            alertVo.setAlertName(alertPO.getDescription());
            alertVo.setFingerprint(alertPO.getFingerprint());
            alertVo.setAlertObject(alertPO.getAlertObject());
            alertVo.setAlertStatus(alertPO.getAlertStatus());
            alertVo.setResponder(alertPO.getResponder());
            alertVo.setAssetType(alertPO.getAssetType());
            alertVo.setNodeId(alertPO.getNodeId());
            alertVo.setNodeName(alertPO.getNodeName());
            alertVo.setCreateTime(alertPO.getCreateTime());
            alertVo.setUpdateTime(alertPO.getUpdateTime());
            alertVo.setPhone(alertPO.getPhone());
            alertVo.setEmail(alertPO.getEmail());
            alertVo.setTenantId(alertPO.getTenantId());
            alertVo.setDeptId(alertPO.getDeptId());
            alertVos.add(alertVo);
        }
        alertPageVo.setItems(alertVos);
        alertPageVo.setCurrentCount(alertVos.size());
        alertPageVo.setTotal(alertPOPage.getTotal());
        return alertPageVo;
    }

    @Override
    public AlertDetailVo getAlertDetail(String alertId) {
        return null;
    }
}
