package com.it.asset.infra.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * Mapper for public.alert
 */
public interface AlertMapper extends BaseMapper<AlertPO> {

    //批量插入告警记录
    int batchInsert(@Param("list") List<AlertPO> alertList);

    /**
     * 按区域分组后，再根据告警级别分组统计数量
     *
     * @param areaGroup 区域编码
     * @return key = severity, value = 该级别告警数量
     */
    List<Map<String, Object>> countGroupBySeverity(@Param("nodeId") String nodeId,
                                                   @Param("areaGroup") String areaGroup,
                                                   @Param("localArea") Integer localArea);


}
