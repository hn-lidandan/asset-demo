alert 告警表
-- ----------------------------
-- Table structure for alert
-- ----------------------------
DROP TABLE IF EXISTS "public"."alert";
CREATE TABLE "public"."alert" (
                                  "id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                  "alert_name" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
                                  "fingerprint" varchar(225) COLLATE "pg_catalog"."default" NOT NULL,
                                  "asset_type" varchar(30) COLLATE "pg_catalog"."default" NOT NULL,
                                  "alert_object" varchar(225) COLLATE "pg_catalog"."default" NOT NULL,
                                  "alert_object_id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                  "monitor_type" varchar(30) COLLATE "pg_catalog"."default" NOT NULL,
                                  "monitor_metric" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                  "create_time" timestamp(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                  "update_time" timestamp(6),
                                  "node_id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                  "severity" varchar(20) COLLATE "pg_catalog"."default" NOT NULL,
                                  "current_value" float8,
                                  "description" varchar(2048) COLLATE "pg_catalog"."default",
                                  "alert_rule" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
                                  "area_group" varchar(20) COLLATE "pg_catalog"."default" NOT NULL,
                                  "local_area" int2 NOT NULL DEFAULT 1,
                                  "alert_status" varchar(20) COLLATE "pg_catalog"."default",
                                  "starts_at" timestamp(6) NOT NULL,
                                  "ends_at" timestamp(6),
                                  "repeat_times" int4,
                                  "notify_time" timestamp(6),
                                  "responder" varchar(64) COLLATE "pg_catalog"."default",
                                  "responder_id" varchar(64) COLLATE "pg_catalog"."default",
                                  "node_name" varchar(225) COLLATE "pg_catalog"."default",
                                  "node_ip" varchar(225) COLLATE "pg_catalog"."default",
                                  "tenant_id" varchar(64) COLLATE "pg_catalog"."default",
                                  "dept_id" varchar(64) COLLATE "pg_catalog"."default"
)
;
ALTER TABLE "public"."alert" OWNER TO "postgres";
COMMENT ON COLUMN "public"."alert"."id" IS '主键';
 COMMENT ON COLUMN "public"."alert"."alert_name" IS '告警名称';
 COMMENT ON COLUMN "public"."alert"."fingerprint" IS '告警标识（指纹）';
 COMMENT ON COLUMN "public"."alert"."asset_type" IS '告警类型';
 COMMENT ON COLUMN "public"."alert"."alert_object" IS '告警对象';
 COMMENT ON COLUMN "public"."alert"."alert_object_id" IS '告警对象ID';
 COMMENT ON COLUMN "public"."alert"."monitor_type" IS '监测类型：日志、指标、健康度';
 COMMENT ON COLUMN "public"."alert"."monitor_metric" IS '监测指标';
 COMMENT ON COLUMN "public"."alert"."create_time" IS '创建时间';
 COMMENT ON COLUMN "public"."alert"."update_time" IS '更新时间';
 COMMENT ON COLUMN "public"."alert"."node_id" IS '节点id';
 COMMENT ON COLUMN "public"."alert"."severity" IS '告警级别';
 COMMENT ON COLUMN "public"."alert"."current_value" IS '当前值（支持任意精度小数）';
 COMMENT ON COLUMN "public"."alert"."description" IS '描述';
 COMMENT ON COLUMN "public"."alert"."alert_rule" IS '告警规则';
 COMMENT ON COLUMN "public"."alert"."area_group" IS '区域分组';
 COMMENT ON COLUMN "public"."alert"."local_area" IS '资源所属网络区域 ';
 COMMENT ON COLUMN "public"."alert"."alert_status" IS '告警状态';
 COMMENT ON COLUMN "public"."alert"."starts_at" IS '告警开始时间';
 COMMENT ON COLUMN "public"."alert"."ends_at" IS '告警结束时间';
 COMMENT ON COLUMN "public"."alert"."repeat_times" IS '告警次数';
 COMMENT ON COLUMN "public"."alert"."notify_time" IS '告警次数';
 COMMENT ON COLUMN "public"."alert"."responder" IS '处置责任人姓名';
 COMMENT ON COLUMN "public"."alert"."responder_id" IS '处置负责人id';
 COMMENT ON COLUMN "public"."alert"."node_ip" IS '节点ip';
 COMMENT ON COLUMN "public"."alert"."tenant_id" IS '租户id';
 COMMENT ON COLUMN "public"."alert"."dept_id" IS '部门id';
 COMMENT ON TABLE "public"."alert" IS '告警信息表';

alert_record 告警记录表
 -- ----------------------------
 -- Table structure for alert_record
 -- ----------------------------
DROP TABLE IF EXISTS "public"."alert_record";
CREATE TABLE "public"."alert_record" (
                                         "id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                         "alert_id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                         "node_id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                         "alert_object" varchar(225) COLLATE "pg_catalog"."default",
                                         "alert_object_id" varchar(64) COLLATE "pg_catalog"."default",
                                         "asset_type" varchar(30) COLLATE "pg_catalog"."default",
                                         "alert_message" text COLLATE "pg_catalog"."default",
                                         "alert_rule" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
                                         "monitor_type" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                         "monitor_metric" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                         "severity" varchar(20) COLLATE "pg_catalog"."default" NOT NULL,
                                         "current_value" float8,
                                         "threshold" numeric(10,2) NOT NULL,
                                         "fingerprint" varchar(225) COLLATE "pg_catalog"."default" NOT NULL,
                                         "local_area" int2 DEFAULT 1,
                                         "suggestions" varchar(2048) COLLATE "pg_catalog"."default",
                                         "starts_at" timestamp(6) NOT NULL,
                                         "ends_at" timestamp(6),
                                         "create_time" timestamp(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                         "node_name" varchar(225) COLLATE "pg_catalog"."default",
                                         "tenant_id" varchar(64) COLLATE "pg_catalog"."default",
                                         "dept_id" varchar(64) COLLATE "pg_catalog"."default"
)
;
ALTER TABLE "public"."alert_record" OWNER TO "postgres";
COMMENT ON COLUMN "public"."alert_record"."id" IS '主键';
 COMMENT ON COLUMN "public"."alert_record"."alert_id" IS '告警ID（与告警信息表关联）';
 COMMENT ON COLUMN "public"."alert_record"."node_id" IS '单位id';
 COMMENT ON COLUMN "public"."alert_record"."alert_object" IS '告警对象';
 COMMENT ON COLUMN "public"."alert_record"."alert_object_id" IS '告警对象ID';
 COMMENT ON COLUMN "public"."alert_record"."asset_type" IS '告警类型';
 COMMENT ON COLUMN "public"."alert_record"."alert_message" IS '告警原文';
 COMMENT ON COLUMN "public"."alert_record"."alert_rule" IS '告警规则';
 COMMENT ON COLUMN "public"."alert_record"."monitor_type" IS '监测类型：日志、指标、健康度';
 COMMENT ON COLUMN "public"."alert_record"."monitor_metric" IS '监测指标';
 COMMENT ON COLUMN "public"."alert_record"."severity" IS '严重程度';
 COMMENT ON COLUMN "public"."alert_record"."current_value" IS '当前值（支持任意精度小数）';
 COMMENT ON COLUMN "public"."alert_record"."threshold" IS '阈值（支持小数）';
 COMMENT ON COLUMN "public"."alert_record"."fingerprint" IS '告警标识（指纹）';
 COMMENT ON COLUMN "public"."alert_record"."local_area" IS '资源所属网络区域 ';
 COMMENT ON COLUMN "public"."alert_record"."suggestions" IS '处置建议';
 COMMENT ON COLUMN "public"."alert_record"."starts_at" IS '告警开始时间';
 COMMENT ON COLUMN "public"."alert_record"."ends_at" IS '告警结束时间';
 COMMENT ON COLUMN "public"."alert_record"."create_time" IS '登表时间';
 COMMENT ON COLUMN "public"."alert_record"."node_name" IS '节点名称';
 COMMENT ON COLUMN "public"."alert_record"."tenant_id" IS '租户id';
 COMMENT ON COLUMN "public"."alert_record"."dept_id" IS '部门id';
 COMMENT ON TABLE "public"."alert_record" IS '原始告警表';


alert_rule 告警规则表
 -- ----------------------------
 -- Table structure for alert_rule
 -- ----------------------------
DROP TABLE IF EXISTS "public"."alert_rule";
CREATE TABLE "public"."alert_rule" (
                                       "id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                       "rule_name" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
                                       "monitor_type" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                       "monitor_metric" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                       "monitor_content" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
                                       "asset_type" varchar(30) COLLATE "pg_catalog"."default" NOT NULL,
                                       "status" varchar(20) COLLATE "pg_catalog"."default" NOT NULL,
                                       "node_id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                       "create_time" timestamp(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                       "update_time" timestamp(6),
                                       "creator" varchar(64) COLLATE "pg_catalog"."default",
                                       "creator_id" varchar(64) COLLATE "pg_catalog"."default",
                                       "node_name" varchar(225) COLLATE "pg_catalog"."default",
                                       "tenant_id" varchar(64) COLLATE "pg_catalog"."default",
                                       "dept_id" varchar(64) COLLATE "pg_catalog"."default"
)
;
ALTER TABLE "public"."alert_rule" OWNER TO "postgres";
COMMENT ON COLUMN "public"."alert_rule"."id" IS '主键';
 COMMENT ON COLUMN "public"."alert_rule"."rule_name" IS '规则名称';
 COMMENT ON COLUMN "public"."alert_rule"."monitor_type" IS '监测类型：日志、指标、健康度';
 COMMENT ON COLUMN "public"."alert_rule"."monitor_metric" IS '监测指标';
 COMMENT ON COLUMN "public"."alert_rule"."monitor_content" IS '检测内容';
 COMMENT ON COLUMN "public"."alert_rule"."asset_type" IS '监控对象类型';
 COMMENT ON COLUMN "public"."alert_rule"."status" IS '状态(启用、停用)';
 COMMENT ON COLUMN "public"."alert_rule"."node_id" IS '单位id';
 COMMENT ON COLUMN "public"."alert_rule"."create_time" IS '创建时间';
 COMMENT ON COLUMN "public"."alert_rule"."update_time" IS '更新时间';
 COMMENT ON COLUMN "public"."alert_rule"."creator" IS '创建人名称';
 COMMENT ON COLUMN "public"."alert_rule"."creator_id" IS '创建人ID';
 COMMENT ON COLUMN "public"."alert_rule"."node_name" IS '节点名称';
 COMMENT ON COLUMN "public"."alert_rule"."tenant_id" IS '租户id';
 COMMENT ON COLUMN "public"."alert_rule"."dept_id" IS '部门id';
 COMMENT ON TABLE "public"."alert_rule" IS '告警规则表';


alert_rule_detail 告警规则详情表
 -- ----------------------------
 -- Table structure for alert_rule_detail
 -- ----------------------------
DROP TABLE IF EXISTS "public"."alert_rule_detail";
CREATE TABLE "public"."alert_rule_detail" (
                                              "id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                              "rule_name" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
                                              "rule_id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                              "monitor_type" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                              "monitor_metric" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                              "asset_type" varchar(30) COLLATE "pg_catalog"."default" NOT NULL,
                                              "severity" varchar(20) COLLATE "pg_catalog"."default" NOT NULL,
                                              "time_range" int4 NOT NULL,
                                              "threshold" numeric(10,2) NOT NULL,
                                              "symbol" varchar(20) COLLATE "pg_catalog"."default" NOT NULL,
                                              "frequency" int4 NOT NULL,
                                              "suggestions" varchar(2048) COLLATE "pg_catalog"."default",
                                              "node_id" varchar(64) COLLATE "pg_catalog"."default" NOT NULL,
                                              "notify_time" timestamp(6),
                                              "create_time" timestamp(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                              "update_time" timestamp(6),
                                              "node_name" varchar(225) COLLATE "pg_catalog"."default",
                                              "tenant_id" varchar(64) COLLATE "pg_catalog"."default",
                                              "dept_id" varchar(64) COLLATE "pg_catalog"."default"
)
;
ALTER TABLE "public"."alert_rule_detail" OWNER TO "postgres";
COMMENT ON COLUMN "public"."alert_rule_detail"."id" IS '主键';
 COMMENT ON COLUMN "public"."alert_rule_detail"."rule_name" IS '规则名称';
 COMMENT ON COLUMN "public"."alert_rule_detail"."rule_id" IS '规则表ID（与告警规则表关联）';
 COMMENT ON COLUMN "public"."alert_rule_detail"."monitor_type" IS '监测类型：日志、指标、健康度';
 COMMENT ON COLUMN "public"."alert_rule_detail"."monitor_metric" IS '监测指标';
 COMMENT ON COLUMN "public"."alert_rule_detail"."asset_type" IS '监控对象类型';
 COMMENT ON COLUMN "public"."alert_rule_detail"."severity" IS '告警级别';
 COMMENT ON COLUMN "public"."alert_rule_detail"."time_range" IS '监测时间范围（分钟）';
 COMMENT ON COLUMN "public"."alert_rule_detail"."threshold" IS '阈值（支持小数）';
 COMMENT ON COLUMN "public"."alert_rule_detail"."symbol" IS '运算符（>、<、=）';
 COMMENT ON COLUMN "public"."alert_rule_detail"."frequency" IS '频率';
 COMMENT ON COLUMN "public"."alert_rule_detail"."suggestions" IS '处置建议';
 COMMENT ON COLUMN "public"."alert_rule_detail"."node_id" IS '单位id';
 COMMENT ON COLUMN "public"."alert_rule_detail"."create_time" IS '创建时间';
 COMMENT ON COLUMN "public"."alert_rule_detail"."update_time" IS '更新时间';
 COMMENT ON COLUMN "public"."alert_rule_detail"."node_name" IS '节点名称';
 COMMENT ON COLUMN "public"."alert_rule_detail"."tenant_id" IS '租户id';
 COMMENT ON COLUMN "public"."alert_rule_detail"."dept_id" IS '部门id';
 COMMENT ON TABLE "public"."alert_rule_detail" IS '告警规则详情表';
