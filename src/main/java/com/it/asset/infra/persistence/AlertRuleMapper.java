package com.it.asset.infra.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Mapper for public.alert_rule
 */
public interface AlertRuleMapper extends BaseMapper<AlertRulePO> {

    //批量插入告警规则
    int batchInsert(@Param("list") List<AlertRulePO> ruleList);
}

