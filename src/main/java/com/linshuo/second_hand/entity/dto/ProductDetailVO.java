package com.linshuo.second_hand.entity.dto;

import com.linshuo.second_hand.entity.ProductImage;
import com.linshuo.second_hand.entity.enums.CategoryEnum;
import com.linshuo.second_hand.entity.enums.ProductStatus;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 商品详情视图对象
 * 用于返回给前端的商品详情信息
 */
@Data
public class ProductDetailVO {

    private Long id;

    private String title;

    private String description;

    private String wechat;

    private List<ProductImage> images;

    private CategoryEnum category;

    private ProductStatus status;

    private BigDecimal price;

    private String mainImageUrl;

    private LocalDateTime createTime;

  @Data
    public static class SellerInfo {
        private String nickname;
        private String avatarUrl;
    }

}