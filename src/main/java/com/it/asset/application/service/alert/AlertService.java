package com.it.asset.application.service.alert;


import com.it.asset.application.dto.alert.AlertQueryDto;
import com.it.asset.application.vo.alert.AlertDetailVo;
import com.it.asset.application.vo.alert.AlertPageVo;
import com.it.asset.application.vo.alert.AlertVo;

public interface AlertService{


    AlertPageVo<AlertVo> getAlertLise(AlertQueryDto queryDto);

    AlertDetailVo getAlertDetail(String alertId);
}
