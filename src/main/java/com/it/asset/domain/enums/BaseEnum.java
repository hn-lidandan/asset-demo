package com.it.asset.domain.enums;

import java.util.Collections;
import java.util.List;

public interface BaseEnum {
    /**
     * 返回字典名
     *
     * @return
     */
    String getDictName();

    /**
     * 返回代码值
     *
     * @return
     */
    String getCode();

    /**
     * 返回描述
     *
     * @return
     */
    String getDesc();


    /**
     * 获取忽略字典项code
     *
     * @return
     */
    default List<String> getIgnoreItemCodes() {
        return Collections.emptyList();
    }
}
