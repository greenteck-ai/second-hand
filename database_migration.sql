-- 为user表添加signature和cover_image字段
-- 执行此SQL前请先备份数据库

-- 检查字段是否存在，如果不存在则添加
-- 添加个性签名字段
ALTER TABLE `user` 
ADD COLUMN IF NOT EXISTS `signature` VARCHAR(255) NULL DEFAULT NULL COMMENT '个性签名' 
AFTER `avatar`;

-- 添加封面图字段
ALTER TABLE `user` 
ADD COLUMN IF NOT EXISTS `cover_image` VARCHAR(255) NULL DEFAULT NULL COMMENT '封面图URL' 
AFTER `signature`;

-- 注意：如果MySQL版本不支持 IF NOT EXISTS，请使用以下SQL（先检查字段是否存在）：
-- ALTER TABLE `user` 
-- ADD COLUMN `signature` VARCHAR(255) NULL DEFAULT NULL COMMENT '个性签名' 
-- AFTER `avatar`;

-- ALTER TABLE `user` 
-- ADD COLUMN `cover_image` VARCHAR(255) NULL DEFAULT NULL COMMENT '封面图URL' 
-- AFTER `signature`;

