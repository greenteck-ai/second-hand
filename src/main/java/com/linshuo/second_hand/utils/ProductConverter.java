package com.linshuo.second_hand.utils;

import com.linshuo.second_hand.entity.Product;
import com.linshuo.second_hand.entity.ProductImage;
import com.linshuo.second_hand.entity.dto.ProductDetailVO;
import com.linshuo.second_hand.entity.dto.ProductListItemVO;
import com.linshuo.second_hand.mapper.ProductImageMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductConverter {

    @Autowired
    private ProductImageMapper productImageMapper;

    public ProductListItemVO toListItemVO(Product product) {
        if (product == null) return null;
        
        ProductListItemVO vo = new ProductListItemVO();
        BeanUtils.copyProperties(product, vo);
        
        if (vo.getMainImageUrl() == null || vo.getMainImageUrl().isEmpty()) {
            List<ProductImage> images = productImageMapper.selectByProductId(product.getId());
            if (images != null && !images.isEmpty()) {
                vo.setMainImageUrl(images.get(0).getUrl());
            }
        }
        return vo;
    }

    public List<ProductListItemVO> toListItemVOList(List<Product> products) {
        if (products == null || products.isEmpty()) return List.of();
        return products.stream().map(this::toListItemVO).toList();
    }

    public ProductDetailVO toDetailVO(Product product) {
        if (product == null) return null;
        
        ProductDetailVO vo = new ProductDetailVO();
        BeanUtils.copyProperties(product, vo);
        vo.setStatus(product.getStatus());
        
        List<ProductImage> images = productImageMapper.selectByProductId(product.getId());
        vo.setImages(images != null ? images : List.of());
        return vo;
    }
}

