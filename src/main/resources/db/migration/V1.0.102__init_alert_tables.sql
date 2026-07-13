-- 初始化告警相关表

CREATE TABLE IF NOT EXISTS public.alert (
    id varchar(64) NOT NULL,
    alert_name varchar(255) NOT NULL,
    fingerprint varchar(225) NOT NULL,
    asset_type varchar(30) NOT NULL,
    alert_object varchar(225) NOT NULL,
    alert_object_id varchar(64) NOT NULL,
    monitor_type varchar(30) NOT NULL,
    monitor_metric varchar(64) NOT NULL,
    create_time timestamp(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time timestamp(6),
    node_id varchar(64) NOT NULL,
    severity varchar(20) NOT NULL,
    current_value double precision,
    description varchar(2048),
    alert_rule varchar(255) NOT NULL,
    area_group varchar(20) NOT NULL,
    local_area smallint NOT NULL DEFAULT 1,
    alert_status varchar(20),
    starts_at timestamp(6) NOT NULL,
    ends_at timestamp(6),
    repeat_times integer,
    notify_time timestamp(6),
    responder varchar(64),
    responder_id varchar(64),
    node_name varchar(225),
    node_ip varchar(225),
    tenant_id varchar(64),
    dept_id varchar(64),
    CONSTRAINT pk_alert PRIMARY KEY (id)
);

COMMENT ON TABLE public.alert IS '告警信息表';
COMMENT ON COLUMN public.alert.id IS '主键';
COMMENT ON COLUMN public.alert.alert_name IS '告警名称';
COMMENT ON COLUMN public.alert.fingerprint IS '告警标识（指纹）';
COMMENT ON COLUMN public.alert.asset_type IS '告警类型';
COMMENT ON COLUMN public.alert.alert_object IS '告警对象';
COMMENT ON COLUMN public.alert.alert_object_id IS '告警对象ID';
COMMENT ON COLUMN public.alert.monitor_type IS '监测类型：日志、指标、健康度';
COMMENT ON COLUMN public.alert.monitor_metric IS '监测指标';
COMMENT ON COLUMN public.alert.create_time IS '创建时间';
COMMENT ON COLUMN public.alert.update_time IS '更新时间';
COMMENT ON COLUMN public.alert.node_id IS '节点id';
COMMENT ON COLUMN public.alert.severity IS '告警级别';
COMMENT ON COLUMN public.alert.current_value IS '当前值（支持任意精度小数）';
COMMENT ON COLUMN public.alert.description IS '描述';
COMMENT ON COLUMN public.alert.alert_rule IS '告警规则';
COMMENT ON COLUMN public.alert.area_group IS '区域分组';
COMMENT ON COLUMN public.alert.local_area IS '资源所属网络区域 ';
COMMENT ON COLUMN public.alert.alert_status IS '告警状态';
COMMENT ON COLUMN public.alert.starts_at IS '告警开始时间';
COMMENT ON COLUMN public.alert.ends_at IS '告警结束时间';
COMMENT ON COLUMN public.alert.repeat_times IS '告警次数';
COMMENT ON COLUMN public.alert.notify_time IS '告警次数';
COMMENT ON COLUMN public.alert.responder IS '处置责任人姓名';
COMMENT ON COLUMN public.alert.responder_id IS '处置负责人id';
COMMENT ON COLUMN public.alert.node_ip IS '节点ip';
COMMENT ON COLUMN public.alert.tenant_id IS '租户id';
COMMENT ON COLUMN public.alert.dept_id IS '部门id';

CREATE TABLE IF NOT EXISTS public.alert_record (
    id varchar(64) NOT NULL,
    alert_id varchar(64) NOT NULL,
    node_id varchar(64) NOT NULL,
    alert_object varchar(225),
    alert_object_id varchar(64),
    asset_type varchar(30),
    alert_message text,
    alert_rule varchar(255) NOT NULL,
    monitor_type varchar(64) NOT NULL,
    monitor_metric varchar(64) NOT NULL,
    severity varchar(20) NOT NULL,
    current_value double precision,
    threshold numeric(10, 2) NOT NULL,
    fingerprint varchar(225) NOT NULL,
    local_area smallint DEFAULT 1,
    suggestions varchar(2048),
    starts_at timestamp(6) NOT NULL,
    ends_at timestamp(6),
    create_time timestamp(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    node_name varchar(225),
    tenant_id varchar(64),
    dept_id varchar(64),
    CONSTRAINT pk_alert_record PRIMARY KEY (id)
);

COMMENT ON TABLE public.alert_record IS '原始告警表';
COMMENT ON COLUMN public.alert_record.id IS '主键';
COMMENT ON COLUMN public.alert_record.alert_id IS '告警ID（与告警信息表关联）';
COMMENT ON COLUMN public.alert_record.node_id IS '单位id';
COMMENT ON COLUMN public.alert_record.alert_object IS '告警对象';
COMMENT ON COLUMN public.alert_record.alert_object_id IS '告警对象ID';
COMMENT ON COLUMN public.alert_record.asset_type IS '告警类型';
COMMENT ON COLUMN public.alert_record.alert_message IS '告警原文';
COMMENT ON COLUMN public.alert_record.alert_rule IS '告警规则';
COMMENT ON COLUMN public.alert_record.monitor_type IS '监测类型：日志、指标、健康度';
COMMENT ON COLUMN public.alert_record.monitor_metric IS '监测指标';
COMMENT ON COLUMN public.alert_record.severity IS '严重程度';
COMMENT ON COLUMN public.alert_record.current_value IS '当前值（支持任意精度小数）';
COMMENT ON COLUMN public.alert_record.threshold IS '阈值（支持小数）';
COMMENT ON COLUMN public.alert_record.fingerprint IS '告警标识（指纹）';
COMMENT ON COLUMN public.alert_record.local_area IS '资源所属网络区域 ';
COMMENT ON COLUMN public.alert_record.suggestions IS '处置建议';
COMMENT ON COLUMN public.alert_record.starts_at IS '告警开始时间';
COMMENT ON COLUMN public.alert_record.ends_at IS '告警结束时间';
COMMENT ON COLUMN public.alert_record.create_time IS '登表时间';
COMMENT ON COLUMN public.alert_record.node_name IS '节点名称';
COMMENT ON COLUMN public.alert_record.tenant_id IS '租户id';
COMMENT ON COLUMN public.alert_record.dept_id IS '部门id';

CREATE TABLE IF NOT EXISTS public.alert_rule (
    id varchar(64) NOT NULL,
    rule_name varchar(255) NOT NULL,
    monitor_type varchar(64) NOT NULL,
    monitor_metric varchar(64) NOT NULL,
    monitor_content varchar(255) NOT NULL,
    asset_type varchar(30) NOT NULL,
    status varchar(20) NOT NULL,
    node_id varchar(64) NOT NULL,
    create_time timestamp(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time timestamp(6),
    creator varchar(64),
    creator_id varchar(64),
    node_name varchar(225),
    tenant_id varchar(64),
    dept_id varchar(64),
    CONSTRAINT pk_alert_rule PRIMARY KEY (id)
);

COMMENT ON TABLE public.alert_rule IS '告警规则表';
COMMENT ON COLUMN public.alert_rule.id IS '主键';
COMMENT ON COLUMN public.alert_rule.rule_name IS '规则名称';
COMMENT ON COLUMN public.alert_rule.monitor_type IS '监测类型：日志、指标、健康度';
COMMENT ON COLUMN public.alert_rule.monitor_metric IS '监测指标';
COMMENT ON COLUMN public.alert_rule.monitor_content IS '检测内容';
COMMENT ON COLUMN public.alert_rule.asset_type IS '监控对象类型';
COMMENT ON COLUMN public.alert_rule.status IS '状态(启用、停用)';
COMMENT ON COLUMN public.alert_rule.node_id IS '单位id';
COMMENT ON COLUMN public.alert_rule.create_time IS '创建时间';
COMMENT ON COLUMN public.alert_rule.update_time IS '更新时间';
COMMENT ON COLUMN public.alert_rule.creator IS '创建人名称';
COMMENT ON COLUMN public.alert_rule.creator_id IS '创建人ID';
COMMENT ON COLUMN public.alert_rule.node_name IS '节点名称';
COMMENT ON COLUMN public.alert_rule.tenant_id IS '租户id';
COMMENT ON COLUMN public.alert_rule.dept_id IS '部门id';

CREATE TABLE IF NOT EXISTS public.alert_rule_detail (
    id varchar(64) NOT NULL,
    rule_name varchar(255) NOT NULL,
    rule_id varchar(64) NOT NULL,
    monitor_type varchar(64) NOT NULL,
    monitor_metric varchar(64) NOT NULL,
    asset_type varchar(30) NOT NULL,
    severity varchar(20) NOT NULL,
    time_range integer NOT NULL,
    threshold numeric(10, 2) NOT NULL,
    symbol varchar(20) NOT NULL,
    frequency integer NOT NULL,
    suggestions varchar(2048),
    node_id varchar(64) NOT NULL,
    notify_time timestamp(6),
    create_time timestamp(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time timestamp(6),
    node_name varchar(225),
    tenant_id varchar(64),
    dept_id varchar(64),
    CONSTRAINT pk_alert_rule_detail PRIMARY KEY (id)
);

COMMENT ON TABLE public.alert_rule_detail IS '告警规则详情表';
COMMENT ON COLUMN public.alert_rule_detail.id IS '主键';
COMMENT ON COLUMN public.alert_rule_detail.rule_name IS '规则名称';
COMMENT ON COLUMN public.alert_rule_detail.rule_id IS '规则表ID（与告警规则表关联）';
COMMENT ON COLUMN public.alert_rule_detail.monitor_type IS '监测类型：日志、指标、健康度';
COMMENT ON COLUMN public.alert_rule_detail.monitor_metric IS '监测指标';
COMMENT ON COLUMN public.alert_rule_detail.asset_type IS '监控对象类型';
COMMENT ON COLUMN public.alert_rule_detail.severity IS '告警级别';
COMMENT ON COLUMN public.alert_rule_detail.time_range IS '监测时间范围（分钟）';
COMMENT ON COLUMN public.alert_rule_detail.threshold IS '阈值（支持小数）';
COMMENT ON COLUMN public.alert_rule_detail.symbol IS '运算符（>、<、=）';
COMMENT ON COLUMN public.alert_rule_detail.frequency IS '频率';
COMMENT ON COLUMN public.alert_rule_detail.suggestions IS '处置建议';
COMMENT ON COLUMN public.alert_rule_detail.node_id IS '单位id';
COMMENT ON COLUMN public.alert_rule_detail.create_time IS '创建时间';
COMMENT ON COLUMN public.alert_rule_detail.update_time IS '更新时间';
COMMENT ON COLUMN public.alert_rule_detail.node_name IS '节点名称';
COMMENT ON COLUMN public.alert_rule_detail.tenant_id IS '租户id';
COMMENT ON COLUMN public.alert_rule_detail.dept_id IS '部门id';
