package com.linshuo.second_hand.entity.dto;

import com.linshuo.second_hand.entity.enums.CategoryEnum;
import com.linshuo.second_hand.entity.enums.ProductStatus;
import lombok.Data;


import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品列表项视图对象
 * 用于返回给前端的商品列表项信息
 */
@Data
public class ProductListItemVO {
    private Long id;
    private String title;
    private BigDecimal price;
    private String mainImageUrl;
    private CategoryEnum category;
    private ProductStatus status;
    private LocalDateTime createTime;
}