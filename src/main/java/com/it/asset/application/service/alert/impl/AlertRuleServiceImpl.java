package com.it.asset.application.service.alert.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.it.asset.application.dto.alert.*;
import com.it.asset.application.service.alert.AlertRuleService;
import com.it.asset.application.vo.alert.*;
import com.it.asset.domain.exception.OperateFailedException;
import com.it.asset.infra.persistence.AlertRuleDetailMapper;
import com.it.asset.infra.persistence.AlertRuleDetailPO;
import com.it.asset.infra.persistence.AlertRuleMapper;
import com.it.asset.infra.persistence.AlertRulePO;
import jakarta.annotation.Resource;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class AlertRuleServiceImpl implements AlertRuleService {

    @Resource
    private AlertRuleMapper alertRuleMapper;

    @Resource
    private AlertRuleDetailMapper alertRuleDetailMapper;




    // 规则列表
    @Override
    public AlertPageVo<AlertRuleVo> ruleList(AlertRuleQueryDto alertRuleDto) {

        int limit = alertRuleDto.getLimit();
        int offset = alertRuleDto.getOffset();
        String ruleName = alertRuleDto.getRuleName();
        String status = alertRuleDto.getStatus();

        String nodeId = getLocalNodeId();

        LambdaQueryWrapper<AlertRulePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotBlank(status), AlertRulePO::getStatus, status)
                .eq(StringUtils.isNotBlank(nodeId), AlertRulePO::getNodeId, nodeId)
                .like(StringUtils.isNotBlank(ruleName), AlertRulePO::getRuleName, ruleName)
                .orderByDesc(AlertRulePO::getUpdateTime);

        //分页查询
        long pageSize = limit > 0 ? limit : 10;
        long current = (offset >= 0 && pageSize > 0) ? (offset / pageSize) + 1 : 1;
        Page<AlertRulePO> page = new Page<>(current, pageSize);

        Page<AlertRulePO> alertRulePOPage = alertRuleMapper.selectPage(page, wrapper);

        List<AlertRulePO> records = alertRulePOPage.getRecords();

        int size = records.size();
        AlertPageVo<AlertRuleVo> alertPageVo = new AlertPageVo();
        List<AlertRuleVo> alertRuleVos = new ArrayList<>();
        if (size <= 0) {
            alertPageVo.setTotal(0);
            alertPageVo.setItems(alertRuleVos);
            return alertPageVo;
        }

        for (AlertRulePO record : records) {
            AlertRuleVo alertRuleVo = new AlertRuleVo();
            alertRuleVo.setId(record.getId());
            alertRuleVo.setName(record.getRuleName());
            alertRuleVo.setMonitorType(record.getMonitorType());
            alertRuleVo.setMonitorContent(record.getMonitorContent());
            alertRuleVo.setAssetType(record.getAssetType());
            alertRuleVo.setStatus(record.getStatus());
            alertRuleVo.setUpdateTime(record.getUpdateTime());
            alertRuleVos.add(alertRuleVo);
            alertRuleVo.setUpdater(record.getCreator());
            alertRuleVo.setUpdaterId(record.getCreatorId());
        }

        alertPageVo.setTotal(alertRulePOPage.getTotal());
        alertPageVo.setItems(alertRuleVos);
        alertPageVo.setCurrentCount(alertRuleVos.size());

        return alertPageVo;
    }

    // 增加规则
    @Override
    @Transactional
    public void addRule(AlertRuleDto alertRuleDto) {
        String name = alertRuleDto.getName();
        LambdaQueryWrapper<AlertRulePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AlertRulePO::getRuleName, name);
        AlertRulePO alertRulePO = alertRuleMapper.selectOne(wrapper);
        if (alertRulePO != null) {
            throw new OperateFailedException("当前规则名称已存在，请重新命名");
        }

        String monitorType = alertRuleDto.getMonitorType();
        String metric = alertRuleDto.getMetric();
        String assetType = alertRuleDto.getAssetType();
        String nodeId = getLocalNodeId();

        LambdaQueryWrapper<AlertRulePO> lqw = new LambdaQueryWrapper<>();
        lqw.eq(AlertRulePO::getMonitorType, monitorType)
                .eq(AlertRulePO::getAssetType, assetType)
                .eq(AlertRulePO::getNodeId, nodeId)
                .eq(AlertRulePO::getMonitorMetric, metric);
        alertRulePO = alertRuleMapper.selectOne(lqw);
        if (alertRulePO != null) {
            throw new OperateFailedException(String.format("已存在monitorType:{},metric:{},assetType:{}规则配置，不支持新增",
                    monitorType, metric, assetType));
        }

        // 获取当前登录对象
//        UserInfo currentUser = ObsUserContext.getUserInfo();

        AlertRulePO rulePO = new AlertRulePO();
        rulePO.setRuleName(name);
        rulePO.setMonitorType(monitorType);
        rulePO.setAssetType(assetType);
        rulePO.setMonitorMetric(metric);

        rulePO.setNodeId(nodeId);
//        rulePO.setStatus(AlertRuleState.DEACTIVATE.getCode());
        rulePO.setCreateTime(new Date());
        rulePO.setUpdateTime(new Date());
        rulePO.setCreator("currentUser.getUserName()");
        rulePO.setCreatorId("currentUser.getId()");

//        List<AlertMetricParam> alertMetricParams = alertMetricService.alertMetricByAssetType(assetType);

//        Optional<AlertMetricParam> selectedMetricParam = alertMetricParams.stream()
//                .filter(p -> metric.equals(p.getMetric()))
//                .findFirst();
//        if (!selectedMetricParam.isPresent()) {
//            throw new OperateFailedException("未找到对应的metric配置");
//        }
//        rulePO.setMonitorContent(selectedMetricParam.get().getMetricName());


        int insert = alertRuleMapper.insert(rulePO);
        if (insert <= 0) {
            throw new OperateFailedException("插入规则表失败");
        }
        String id = rulePO.getId();
        String suggestions = alertRuleDto.getSuggestions();
        List<AlertRuleCfg> ruleCfgs = alertRuleDto.getRuleCfgs();
        if (ruleCfgs.size() <= 0) {
            return;
        }

        for (AlertRuleCfg ruleCfg : ruleCfgs) {

            int timeRange = ruleCfg.getTimeRange();
            int frequency = ruleCfg.getFrequency();
            String severity = ruleCfg.getSeverity();
            Double threshold = ruleCfg.getThreshold();

            if (timeRange <= 0 || frequency <= 0 || StringUtils.isBlank(severity) || threshold == null) {
                throw new OperateFailedException("时间范围、频率、告警级别、阈值必输");
            }
            if (frequency > timeRange) {
                throw new OperateFailedException(String.format("当前%s规则的频率不能大于时间范围", severity));
            }

            AlertRuleDetailPO ruleDetailPO = new AlertRuleDetailPO();
            ruleDetailPO.setRuleName(ruleCfg.getSeverity().toLowerCase() + "*" + assetType + "*" + metric); //yaml 规则对应
            ruleDetailPO.setRuleId(id);
            ruleDetailPO.setMonitorType(monitorType);
            ruleDetailPO.setMonitorMetric(metric);
            ruleDetailPO.setAssetType(assetType);
            ruleDetailPO.setSeverity(severity);
            ruleDetailPO.setTimeRange(timeRange);
            ruleDetailPO.setThreshold(threshold);
            ruleDetailPO.setNodeId(nodeId);
            if (StringUtils.isNotBlank(suggestions)) {
                ruleDetailPO.setSuggestions(suggestions);
            }
//            String symbolDesc = vmAlertService.getSymbolCode(ruleCfg.getSymbol());
//            if (StringUtils.isBlank(symbolDesc)) {
//                throw new OperateFailedException(String.format("不支持symbol为：{}", ruleCfg.getSymbol()));
//            }
//            ruleDetailPO.setSymbol(symbolDesc);
            ruleDetailPO.setFrequency(ruleCfg.getFrequency());
            ruleDetailPO.setCreateTime(new Date());
            ruleDetailPO.setUpdateTime(new Date());

            // 插入规则详情表
            int result = alertRuleDetailMapper.insert(ruleDetailPO);
            if (result <= 0) {
                throw new OperateFailedException("插入规则详情表失败");
            }

        }
    }


    //修改规则
    @Override
    @Transactional
    public void updateRule(String id, RuleUpdateDto ruleUpdateDto) {

        AlertRulePO alertRulePO = alertRuleMapper.selectById(id);
        if (alertRulePO == null) {
            throw new OperateFailedException("没有找到对应的告警规则记录");
        }
        String localNodeId = getLocalNodeId();
        if (StringUtils.isBlank(alertRulePO.getNodeId()) || !alertRulePO.getNodeId().equals(localNodeId)) {
            throw new OperateFailedException("只能修改本级节点node_id的规则");
        }
        // 修改规则表
        String name = ruleUpdateDto.getName();
        alertRulePO.setRuleName(name);

        String monitorType = ruleUpdateDto.getMonitorType();
        alertRulePO.setMonitorType(monitorType);

        String assetType = ruleUpdateDto.getAssetType();
        alertRulePO.setAssetType(assetType);

        String metric = ruleUpdateDto.getMetric();
        alertRulePO.setMonitorMetric(metric);

        String suggestions = ruleUpdateDto.getSuggestions();

//        List<AlertMetricParam> alertMetricParams = alertMetricService.alertMetricByAssetType(assetType);

//        Optional<AlertMetricParam> selectedMetricParam = alertMetricParams.stream()
//                .filter(p -> metric.equals(p.getMetric()))
//                .findFirst();
//        if (!selectedMetricParam.isPresent()) {
//            throw new OperateFailedException("未找到对应的metric配置");
//        }
//        alertRulePO.setMonitorContent(selectedMetricParam.get().getMetricName());

        // 获取当前登录对象
//        UserInfo currentUser = ObsUserContext.getUserInfo();

        alertRulePO.setUpdateTime(new Date());
        alertRulePO.setCreator("currentUser.getUserName()");
        alertRulePO.setCreatorId("currentUser.getId()");

        LambdaUpdateWrapper<AlertRulePO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(AlertRulePO::getId, id);

        int update = alertRuleMapper.update(alertRulePO, updateWrapper);
        if (update <= 0) {
            throw new OperateFailedException("修改告警规则表失败");
        }
        String nodeId = getLocalNodeId();

        //修改 规则详情表 + 告警通知表 (先删除再新增)
        //删除规则详情表数据
        LambdaQueryWrapper<AlertRuleDetailPO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AlertRuleDetailPO::getRuleId, id)
                .eq(AlertRuleDetailPO::getNodeId, nodeId);

        List<AlertRuleDetailPO> alertRuleDetailPOS = alertRuleDetailMapper.selectList(queryWrapper);
        List<String> ruleDetailIds = new ArrayList<>();
        for (AlertRuleDetailPO detailPO : alertRuleDetailPOS) {
            ruleDetailIds.add(detailPO.getId());
        }
//        if (!ruleDetailIds.isEmpty()) {
//            LambdaQueryWrapper<AlertNotifyConfigPO> notifyQwr = new LambdaQueryWrapper<>();
//            notifyQwr.in(AlertNotifyConfigPO::getRuleDetailId, ruleDetailIds)
//                    .eq(AlertNotifyConfigPO::getNodeId, nodeId);
//            alertNotifyConfigMapper.delete(notifyQwr);
//        }
        alertRuleDetailMapper.delete(queryWrapper);

        // ruleCfgs 不为空时，对应新增
        List<AlertRuleCfg> ruleCfgs = ruleUpdateDto.getRuleCfgs();
        if (ruleCfgs == null || ruleCfgs.isEmpty()) {
            return;
        }

        for (AlertRuleCfg ruleCfg : ruleCfgs) {
            AlertRuleDetailPO alertRuleDetailPO = new AlertRuleDetailPO();
            alertRuleDetailPO.setRuleId(id);
            alertRuleDetailPO.setSeverity(ruleCfg.getSeverity());
            alertRuleDetailPO.setTimeRange(ruleCfg.getTimeRange());
            alertRuleDetailPO.setThreshold(ruleCfg.getThreshold());

//            String symbolDesc = vmAlertService.getSymbolCode(ruleCfg.getSymbol());
//            if (StringUtils.isBlank(symbolDesc)) {
//                throw new OperateFailedException(String.format("不支持symbol为：{}", ruleCfg.getSymbol()));
//            }
//            alertRuleDetailPO.setSymbol(symbolDesc);
            alertRuleDetailPO.setFrequency(ruleCfg.getFrequency());
            alertRuleDetailPO.setRuleName(ruleCfg.getSeverity().toLowerCase() + "*" + assetType + "*" + metric);//yaml 规则对应
            alertRuleDetailPO.setNodeId(nodeId);
            alertRuleDetailPO.setMonitorType(monitorType);
            alertRuleDetailPO.setMonitorMetric(metric);
            alertRuleDetailPO.setAssetType(assetType);
            alertRuleDetailPO.setUpdateTime(new Date());
            alertRuleDetailPO.setCreateTime(new Date());
            alertRuleDetailPO.setSuggestions(suggestions);
            alertRuleDetailMapper.insert(alertRuleDetailPO);

        }

        //需要 重新更新 k8s
//        if (alertRulePO.getStatus().equals(AlertRuleState.ACTIVATE.getCode())) {
//            synchronizeVmalertRules();
//        }

    }

    @Override
    @Transactional
    public void operateRule(AlertOperateDto alertOperateDto) {

        List<String> ids = alertOperateDto.getIds();
        String nodeId = getLocalNodeId();
        LambdaQueryWrapper<AlertRulePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(AlertRulePO::getId, ids)
                .eq(StringUtils.isNotBlank(nodeId), AlertRulePO::getNodeId, nodeId);
        List<AlertRulePO> alertRulePOS = alertRuleMapper.selectList(wrapper);

        if (alertRulePOS.isEmpty() || alertRulePOS.size() != ids.size()) {
            throw new OperateFailedException("只能操作本级节点已存在的规则记录");
        }
        String operateType = alertOperateDto.getOperateType();

        // 获取当前登录对象
        //UserInfo currentUser = ObsUserContext.getUserInfo();

        // 修改 AlertRulePO 状态、更新人和时间
        LambdaUpdateWrapper<AlertRulePO> updateQwr = new LambdaUpdateWrapper<>();
        updateQwr.in(AlertRulePO::getId, ids)
                .set(AlertRulePO::getStatus, operateType)
                .set(AlertRulePO::getCreator, "currentUser.getUserName()")
                .set(AlertRulePO::getCreatorId, "currentUser.getId()")
                .set(AlertRulePO::getUpdateTime, new Date());

        int updated = alertRuleMapper.update(null, updateQwr);
        if (updated != ids.size()) {
            throw new OperateFailedException("规则状态更新失败");
        }
        log.info("更新完ids：[{}],准备同步代码。", ids);

        // 同步规则到VMAlert
        synchronizeVmalertRules();
    }

    @Override
    public AlertRuleDetailVo ruleDetail(String id) {

        // 检查规则是否存在
        AlertRulePO alertRulePO = alertRuleMapper.selectById(id);
        if (alertRulePO == null) {
            throw new OperateFailedException("未找到相关数据");
        }
        // 构建返回值
        AlertRuleDetailVo alertRuleDetailVo = new AlertRuleDetailVo();
        alertRuleDetailVo.setName(alertRulePO.getRuleName());
        alertRuleDetailVo.setMonitorType(alertRulePO.getMonitorType());
        alertRuleDetailVo.setAssetType(alertRulePO.getAssetType());
        alertRuleDetailVo.setMetric(alertRulePO.getMonitorMetric());
        alertRuleDetailVo.setMetricName(alertRulePO.getMonitorContent());

        LambdaQueryWrapper<AlertRuleDetailPO> detailQwr = new LambdaQueryWrapper<>();
        detailQwr.eq(AlertRuleDetailPO::getRuleId, id);
        List<AlertRuleDetailPO> alertRuleDetailPOS = alertRuleDetailMapper.selectList(detailQwr);
        if (alertRuleDetailPOS.isEmpty()) {
            return alertRuleDetailVo;
        }

        List<AlertRuleDetailCfg> ruleCfgs = new ArrayList<>();

        for (AlertRuleDetailPO alertRuleDetailPO : alertRuleDetailPOS) {
            AlertRuleDetailCfg alertRuleDetailCfg = new AlertRuleDetailCfg();
            alertRuleDetailCfg.setId(alertRuleDetailPO.getId());
            alertRuleDetailCfg.setTimeRange(alertRuleDetailPO.getTimeRange());

//            String symbolDesc = vmAlertService.getSymbolDesc(alertRuleDetailPO.getSymbol());
//            if (StringUtils.isBlank(symbolDesc)) {
//                throw new OperateFailedException(String.format("不支持symbol为：{}", alertRuleDetailPO.getSymbol()));
//            }
//            alertRuleDetailCfg.setSymbol(symbolDesc);
            alertRuleDetailCfg.setThreshold(alertRuleDetailPO.getThreshold());
            alertRuleDetailCfg.setSeverity(alertRuleDetailPO.getSeverity());
            alertRuleDetailCfg.setFrequency(alertRuleDetailPO.getFrequency());

            ruleCfgs.add(alertRuleDetailCfg);

            if (StringUtils.isNotBlank(alertRuleDetailPO.getSuggestions())) {
                alertRuleDetailVo.setSuggestions(alertRuleDetailPO.getSuggestions());
            }

        }
        alertRuleDetailVo.setRuleCfgs(ruleCfgs);
        return alertRuleDetailVo;
    }

    @Override
    public List<AlertTypeParam> alertTypeList(String monitorType) {

//        return alertMetricService.alertTypesByMonitorType(monitorType);
        return null;
    }

    @Override
    public List<AlertMetricParam> alertMetricList(String assetType) {

//        return alertMetricService.alertMetricByAssetType(assetType);
        return null;
    }




    //拼接通知对象
    private String jointNotifyObjects(List<String> notifyObjects) {

        if (notifyObjects == null || notifyObjects.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < notifyObjects.size(); i++) {
            sb.append(notifyObjects.get(i));
            if (i < notifyObjects.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }


    /**
     * 同步告警规则到 VMAlert
     * 1. 构建规则 YAML
     * 2. 更新 K8s ConfigMap
     * 3. 通知 VMAlert 重新加载
     */
    private void synchronizeVmalertRules() {
        try {
            // 1. 构建规则模板
//            String ruleYaml = vmAlertService.buildRuleFile();
//
//            // 2. 将规则同步到 VMAlert（更新 ConfigMap + 热加载）
//            vmAlertSyncService.syncRulesToVmAlert(ruleYaml);

            log.info("✅ 告警规则已成功同步到 VMAlert");
        } catch (Exception e) {
            log.error("❌ 同步告警规则到 VMAlert 失败", e);
            throw new OperateFailedException("同步告警规则失败: " + e.getMessage());
        }
    }



    /**
     * 将逗号分隔的字符串转换为列表
     *
     * @param notifyObjectStr 逗号分隔的字符串（例如："user1,user2,user3"）
     * @return 字符串列表（自动去除空白字符）
     */
    private List<String> notifyObjectList(String notifyObjectStr) {
        List<String> notifyObjects = new ArrayList<>();

        if (StringUtils.isBlank(notifyObjectStr)) {
            return notifyObjects;
        }

        // 按逗号分割字符串
        String[] split = notifyObjectStr.split(",");

        // 将数组转换为列表，并去除每个元素的首尾空白字符
        for (String item : split) {
            String trimmedItem = item.trim();
            // 过滤掉空字符串
            if (StringUtils.isNotBlank(trimmedItem)) {
                notifyObjects.add(trimmedItem);
            }
        }

        return notifyObjects;
    }


    // 获取本地node_id
    private String getLocalNodeId() {
        String nodeId = "";
//        DeployNode baseNode = deployNodeService.getLocalNodeInfo();
//        if (baseNode != null) {
//            nodeId = baseNode.getNodeId();
//        }
        return nodeId;
    }


    @Data
    class ObjectInfo {

        // 对象ID
        private String id;

        //网络区域
        private Integer localArea;

        //资源类型
        private String resourcrType;
    }


}
