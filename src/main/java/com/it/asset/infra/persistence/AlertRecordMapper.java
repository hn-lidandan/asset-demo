package com.it.asset.infra.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Mapper for public.alert_record
 */
public interface AlertRecordMapper extends BaseMapper<AlertRecordPO> {

    //批量插入告警记录
    int batchInsert(@Param("list") List<AlertRecordPO> recordList);
}

