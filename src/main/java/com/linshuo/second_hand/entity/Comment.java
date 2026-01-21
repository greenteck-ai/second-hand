package com.linshuo.second_hand.entity;


import lombok.Data;
import java.time.LocalDateTime;

/**
 * 商品评论实体类
 */
@Data
public class Comment {

    private Long id;

    private Long productId;

    private Long userId;

    private String content;

    private Long parentId;

    private Long replyToUserId;

    private LocalDateTime createTime;


}