package com.linshuo.second_hand.mapper;

import com.linshuo.second_hand.entity.Favorite;
import com.linshuo.second_hand.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FavoriteMapper {

    int insert(Favorite favorite);

    int delete(@Param("userId") Long userId, @Param("productId") Long productId);

    Favorite selectOne(@Param("userId") Long userId, @Param("productId") Long productId);

    /**
     * 查询用户收藏的商品列表（只返回在售商品）
     */
    List<Product> selectProductsByUser(@Param("userId") Long userId);
}

