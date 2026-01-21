package com.linshuo.second_hand.service.impl;

import com.linshuo.second_hand.entity.Favorite;
import com.linshuo.second_hand.entity.Product;
import com.linshuo.second_hand.entity.dto.ProductListItemVO;
import com.linshuo.second_hand.entity.enums.ProductStatus;
import com.linshuo.second_hand.mapper.FavoriteMapper;
import com.linshuo.second_hand.mapper.ProductMapper;
import com.linshuo.second_hand.service.FavoriteService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FavoriteServiceImpl implements FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    @Autowired
    private ProductMapper productMapper;

    @Override
    @Transactional
    public void addFavorite(Long userId, Long productId) {
        if (userId == null || productId == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new IllegalArgumentException("商品不存在");
        }
        if (product.getStatus() != ProductStatus.ON_SALE) {
            throw new IllegalArgumentException("商品未在售，无法收藏");
        }

        // 已存在则直接返回
        Favorite exist = favoriteMapper.selectOne(userId, productId);
        if (exist != null) {
            return;
        }

        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setProductId(productId);
        favorite.setCreateTime(LocalDateTime.now());
        favoriteMapper.insert(favorite);
    }

    @Override
    @Transactional
    public void removeFavorite(Long userId, Long productId) {
        if (userId == null || productId == null) {
            throw new IllegalArgumentException("参数不能为空");
        }
        favoriteMapper.delete(userId, productId);
    }

    @Override
    public List<ProductListItemVO> listMyFavorites(Long userId) {
        if (userId == null) {
            return List.of();
        }
        List<Product> products = favoriteMapper.selectProductsByUser(userId);
        return products.stream().map(p -> {
            ProductListItemVO vo = new ProductListItemVO();
            BeanUtils.copyProperties(p, vo);
            return vo;
        }).collect(Collectors.toList());
    }
}

