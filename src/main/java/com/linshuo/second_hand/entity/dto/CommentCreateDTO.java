package com.linshuo.second_hand.entity.dto;


import lombok.Data;


/**
 * 评论创建数据传输对象
 * 用于接收前端提交的评论信息
 */
@Data

public class CommentCreateDTO {

    private Long productId;  //评论的商品id

    private String content;  //评论内容

    private Integer parentId;  //父评论id，回复的是哪条评论的id，（如果是顶级评论则为0）

}