package com.linshuo.second_hand.entity.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;


/**
 * 评论视图对象
 * 用于返回给前端的评论信息
 */
@Data
public class CommentVO {
    private Long id;
    private Long userId;
    private Long parentId;
    private String username;  //评论者用户名
    private String avatarUrl;  //评论者头像
    private String content;  //评论内容
    private LocalDateTime createTime;
    private List<CommentVO> replies = new ArrayList<>();  //回复列表
}