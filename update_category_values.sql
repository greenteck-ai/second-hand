-- ============================================
-- 更新商品分类值 SQL 脚本
-- 将旧的分类值更新为新的枚举值
-- ============================================

-- 查看当前有哪些分类值
SELECT DISTINCT category, COUNT(*) as count 
FROM `product` 
GROUP BY category;

-- 更新 ELECTRONICS 为 DIGITAL
UPDATE `product` 
SET category = 'DIGITAL' 
WHERE category = 'ELECTRONICS';

-- 更新 CLOTHING 为 FASHION
UPDATE `product` 
SET category = 'FASHION' 
WHERE category = 'CLOTHING';

-- 验证更新结果
SELECT DISTINCT category, COUNT(*) as count 
FROM `product` 
GROUP BY category;

-- 确认所有分类值都在新的枚举范围内
SELECT DISTINCT category 
FROM `product` 
WHERE category NOT IN ('DIGITAL', 'FASHION', 'SPORTS', 'BEAUTY', 'ACCESSORY', 'FOOD', 'STUDY', 'OUTDOOR', 'NICHE');

