package com.linshuo.second_hand.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ProductImage {
    private Long id;
    private Long productId;
    private String url;
    private Integer sortOrder;
    private LocalDateTime createTime;

}