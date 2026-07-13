package com.it.asset.application.service.alert;


import com.it.asset.application.dto.alert.AlertOperateDto;
import com.it.asset.application.dto.alert.AlertRuleDto;
import com.it.asset.application.dto.alert.AlertRuleQueryDto;
import com.it.asset.application.dto.alert.RuleUpdateDto;
import com.it.asset.application.vo.alert.*;

import java.util.List;

public interface AlertRuleService {


    AlertPageVo<AlertRuleVo> ruleList(AlertRuleQueryDto alertRuleDto);

    void addRule(AlertRuleDto alertRuleDto);

    void updateRule(String id, RuleUpdateDto ruleUpdateDto);

    void operateRule(AlertOperateDto alertOperateDto);

    AlertRuleDetailVo ruleDetail(String id);

    List<AlertTypeParam> alertTypeList(String monitorType);

    List<AlertMetricParam>  alertMetricList(String assetType);



}
