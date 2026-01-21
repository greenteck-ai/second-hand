package com.linshuo.second_hand.mapper;

import com.linshuo.second_hand.entity.ProductImage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品图片数据访问接口
 */
@Mapper
public interface ProductImageMapper {

    /**
     * 插入商品图片
     * @param productImage 商品图片对象
     * @return 影响的行数
     */
    int insert(ProductImage productImage);

    /**
     * 批量插入商品图片
     * @param images 商品图片列表
     * @return 影响的行数
     */
    int insertBatch(@Param("images") List<ProductImage> images);

    /**
     * 根据商品ID查询所有图片
     * @param productId 商品ID
     * @return 图片列表
     */
    List<ProductImage> selectByProductId(@Param("productId") Long productId);

    /**
     * 根据商品ID删除所有图片
     * @param productId 商品ID
     * @return 影响的行数
     */
    int deleteByProductId(@Param("productId") Long productId);
}

