package com.linshuo.second_hand.mapper;

import com.linshuo.second_hand.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品数据访问接口
 * 定义商品相关的数据库操作方法
 */
@Mapper
public interface ProductMapper {

    /**
     * 插入新商品
     * @param product 商品对象
     * @return 影响的行数
     */
    int insert(Product product);

    /**
     * 根据ID查询商品
     * @param id 商品ID
     * @return 商品对象
     */
    Product selectById(@Param("id") Long id);

    /**
     * 查询所有商品
     * @return 商品列表
     */
    List<Product> selectAll();

    /**
     * 根据用户ID查询该用户发布的所有商品
     * @param userId 用户ID
     * @return 商品列表
     */
    List<Product> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据分类ID查询商品
     * @param categoryId 分类ID
     * @return 商品列表
     */
    List<Product> selectByCategoryId(@Param("categoryId") Integer categoryId);

    /**
     * 更新商品信息
     * @param product 商品对象
     * @return 影响的行数
     */
    int update(Product product);

    /**
     * 根据ID删除商品
     * @param id 商品ID
     * @return 影响的行数
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 根据用户ID删除该用户的所有商品
     * @param userId 用户ID
     * @return 影响的行数
     */
    int deleteByUserId(@Param("userId") Integer userId);

    /**
     * 分页查询商品（支持按分类、价格范围等条件筛选）
     * @param category 分类枚举字符串（可选，如 "ELECTRONICS"）
     * @param minPrice 最低价格（可选）
     * @param maxPrice 最高价格（可选）
     * @param oldLevel 成色等级（可选）
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 商品列表
     */
    List<Product> selectByPage(
            @Param("category") String category,
            @Param("minPrice") java.math.BigDecimal minPrice,
            @Param("maxPrice") java.math.BigDecimal maxPrice,
            @Param("oldLevel") Integer oldLevel,
            @Param("offset") Integer offset,
            @Param("limit") Integer limit
    );

    /**
     * 统计符合条件的商品总数
     * @param category 分类枚举字符串（可选，如 "ELECTRONICS"）
     * @param minPrice 最低价格（可选）
     * @param maxPrice 最高价格（可选）
     * @param oldLevel 成色等级（可选）
     * @return 商品总数
     */
    int countByCondition(
            @Param("category") String category,
            @Param("minPrice") java.math.BigDecimal minPrice,
            @Param("maxPrice") java.math.BigDecimal maxPrice,
            @Param("oldLevel") Integer oldLevel
    );

    /**
     * 关键字搜索（标题或描述）
     */
    List<Product> searchByKeyword(
            @Param("keyword") String keyword,
            @Param("offset") Integer offset,
            @Param("limit") Integer limit
    );

    /**
     * 关键字搜索结果总数
     */
    int countByKeyword(@Param("keyword") String keyword);
}
