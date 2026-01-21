-- ============================================
-- 数据库诊断SQL脚本
-- 用于排查 MyBatisSystemException 问题
-- ============================================

-- 1. 检查 product 表是否存在
SHOW TABLES LIKE 'product';

-- 2. 检查 product 表结构
DESCRIBE `product`;
-- 或者
SHOW CREATE TABLE `product`;

-- 3. 检查表中的数据（前5条）
SELECT 
    id,
    user_id,
    category,
    status,
    title,
    price,
    create_time
FROM `product` 
LIMIT 5;

-- 4. 检查 category 字段的所有唯一值
SELECT DISTINCT category FROM `product`;

-- 5. 检查 status 字段的所有唯一值
SELECT DISTINCT status FROM `product`;

-- 6. 检查是否有 NULL 值
SELECT 
    COUNT(*) as total,
    SUM(CASE WHEN category IS NULL THEN 1 ELSE 0 END) as null_category,
    SUM(CASE WHEN status IS NULL THEN 1 ELSE 0 END) as null_status,
    SUM(CASE WHEN user_id IS NULL THEN 1 ELSE 0 END) as null_user_id
FROM `product`;

-- 7. 测试查询（模拟 MyBatis 的查询）
SELECT * 
FROM `product` 
WHERE status = 'ON_SALE' 
ORDER BY create_time DESC 
LIMIT 0, 100;

