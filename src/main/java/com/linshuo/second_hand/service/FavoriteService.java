package com.linshuo.second_hand.service;

import com.linshuo.second_hand.entity.dto.ProductListItemVO;
import java.util.List;

public interface FavoriteService {

    /**
     * 添加收藏
     */
    void addFavorite(Long userId, Long productId);

    /**
     * 取消收藏
     */
    void removeFavorite(Long userId, Long productId);

    /**
     * 我的收藏列表（只返回在售商品）
     */
    List<ProductListItemVO> listMyFavorites(Long userId);
}

