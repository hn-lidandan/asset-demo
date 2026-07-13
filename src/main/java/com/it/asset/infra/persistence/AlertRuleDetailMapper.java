package com.it.asset.infra.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Mapper for public.alert_rule_detail
 */
public interface AlertRuleDetailMapper extends BaseMapper<AlertRuleDetailPO> {


    //批量插入告警规则详情
    int batchInsert(@Param("list") List<AlertRuleDetailPO> detailList);
}

