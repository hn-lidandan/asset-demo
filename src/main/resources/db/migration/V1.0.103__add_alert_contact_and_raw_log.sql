-- 新增告警联系人信息和原始日志字段

ALTER TABLE public.alert
    ADD COLUMN IF NOT EXISTS phone varchar(64),
    ADD COLUMN IF NOT EXISTS email varchar(255);

COMMENT ON COLUMN public.alert.phone IS '手机号';
COMMENT ON COLUMN public.alert.email IS '邮箱';

ALTER TABLE public.alert_record
    ADD COLUMN IF NOT EXISTS raw_log text;

COMMENT ON COLUMN public.alert_record.raw_log IS '原始日志';
