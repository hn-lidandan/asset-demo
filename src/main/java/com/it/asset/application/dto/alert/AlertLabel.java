package com.it.asset.application.dto.alert;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "label对象")
@JsonIgnoreProperties(ignoreUnknown = true)
public class AlertLabel {
    private static final String HOST = "host";
    private static final String VIRTUAL_MACHINE = "virtual_machine";
    private static final String K8S = "k8s";
    private static final String SERVICE = "service";

    @JsonProperty("alertname")
    private String alertName;

    private String alertgroup;

    private String instance;

    @JsonProperty("alert_type")
    private String alertType;

    @JsonProperty("asset_type")
    private String assetType;

    private String severity;

    @JsonProperty("object_name")
    private String objectName;

    @JsonProperty("object_type")
    private String objectType;

    private String cluster;

    @Schema(description = "区域分组 gdzd、jdzd、fxzd")
    @JsonProperty("area_group")
    private String areaGroup;

    @Schema(description = "网络区域")
    @JsonProperty("local_area")
    private String localArea;

    @JsonProperty("org_id")
    private String orgId;

    private String job;

    @JsonProperty("rule_id")
    private String ruleId;

    @JsonProperty("monitor_type")
    private String monitorType;

    private String metric;

    private String device;

    private String fstype;

    private String mountpoint;


    // 特有定位字段

    // ------- host  和 virtual_machine  -------
    @JsonProperty("host_name")
    private String hostName;

    @JsonProperty("host_ip")
    private String hostIp;

    //  ------- k8s -------
    @JsonProperty("node_name")
    private String nodeName;

    @JsonProperty("node_ip")
    private String nodeIp;

    @JsonProperty("node_type")
    private String nodeType;

    // ------ service -------
    @JsonProperty("pod_name")
    private String podName;

    @JsonProperty("service_name")
    private String serviceName;

    private String namespace;

    @JsonProperty("container_name")
    private String containerName;


    public String convertLocation(String assetType) {
        StringBuffer location = new StringBuffer();
        if (assetType == null) {
            return "";
        }

        if (assetType.equals(HOST) || assetType.equals(VIRTUAL_MACHINE)) {
            // 字符串为 host_ip = "xxxx",host_name = "xxxx"
            boolean first = true;
            if (hostIp != null && !hostIp.isEmpty()) {
                location.append("host_ip = \"").append(hostIp).append("\"");
                first = false;
            }
            if (hostName != null && !hostName.isEmpty()) {
                if (!first) {
                    location.append(",");
                }
                location.append("host_name = \"").append(hostName).append("\"");
            }
        }

        if (assetType.equals(K8S)) {
            // 字符串为 node_name = "xxxx",node_ip = "xxxx",node_type = "xxxx"
            boolean first = true;
            if (nodeName != null && !nodeName.isEmpty()) {
                location.append("node_name = \"").append(nodeName).append("\"");
                first = false;
            }
            if (nodeIp != null && !nodeIp.isEmpty()) {
                if (!first) {
                    location.append(",");
                }
                location.append("node_ip = \"").append(nodeIp).append("\"");
                first = false;
            }
            if (nodeType != null && !nodeType.isEmpty()) {
                if (!first) {
                    location.append(",");
                }
                location.append("node_type = \"").append(nodeType).append("\"");
            }
        }

        if (assetType.equals(SERVICE)) {
            // 字符串为 pod_name = "xxxx",service_name = "xxxx",namespace = "xxxx",container_name = ""
            boolean first = true;
            if (podName != null && !podName.isEmpty()) {
                location.append("pod_name = \"").append(podName).append("\"");
                first = false;
            }
            if (serviceName != null && !serviceName.isEmpty()) {
                if (!first) {
                    location.append(",");
                }
                location.append("service_name = \"").append(serviceName).append("\"");
                first = false;
            }
            if (namespace != null && !namespace.isEmpty()) {
                if (!first) {
                    location.append(",");
                }
                location.append("namespace = \"").append(namespace).append("\"");
                first = false;
            }
            if (containerName != null && !containerName.isEmpty()) {
                if (!first) {
                    location.append(",");
                }
                location.append("container_name = \"").append(containerName).append("\"");
            }

        }

        return location.toString();

    }

}
