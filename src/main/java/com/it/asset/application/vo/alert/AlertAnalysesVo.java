package com.it.asset.application.vo.alert;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@Schema(description = "告警分析")
public class AlertAnalysesVo {

    @Schema(description = "指标")
    private String metricName;

    @Schema(description = "数据点列表")
    private List<DataPoint> dataPoints;

    @Schema(description = "阈值列表")
    private List<Threshold> thresholds;


    /**
     * 单个数据点
     */
    @Data
    @NoArgsConstructor
    @Schema(description = "时序数据点")
    public static class DataPoint {

        @Schema(description = "时间戳", example = "1760925690708")
        private Long timestamp;

        @Schema(description = "指标值", example = "7.8")
        private Double value;

        /**
         * 构造函数：从原始数据创建
         */
        public DataPoint(Long timestamp, Double value) {
            this.timestamp = timestamp;
            this.value = value;
        }

    }

    @Data
    @NoArgsConstructor
    @Schema(description = "阈值实体")
    public static class Threshold {

        @Schema(description = "值", example = "90")
        private Double value;

        @Schema(description = "名称")
        private String label;

        /**
         * 构造函数：从原始数据创建
         */
        public Threshold(Double value, String label) {
            this.value = value;
            this.label = label;
        }

    }
}
