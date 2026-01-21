package com.linshuo.second_hand.entity;

import com.linshuo.second_hand.entity.enums.CategoryEnum;
import com.linshuo.second_hand.entity.enums.ProductStatus;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class Product {
    private Long id;
    private Long userId;
    private CategoryEnum category;
    private String title;
    private String description;
    private String wechat;
    private ProductStatus status;
    private String mainImageUrl;
    private BigDecimal price;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private List<ProductImage> images = new ArrayList<>();

}


