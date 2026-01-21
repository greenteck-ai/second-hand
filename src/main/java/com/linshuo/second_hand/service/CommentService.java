package com.linshuo.second_hand.service;

import com.linshuo.second_hand.entity.dto.CommentCreateDTO;
import com.linshuo.second_hand.entity.dto.CommentVO;
import com.linshuo.second_hand.entity.enums.RoleEnum;

import java.util.List;

public interface CommentService {

    /**
     * 发表评论
     */
    void addComment(CommentCreateDTO dto, Long userId);

    /**
     * 获取商品的评论树
     */
    List<CommentVO> listByProductId(Long productId);

    /**
     * 删除评论（本人、商品主人、管理员可删），连同其子孙一起删除
     */
    void deleteComment(Long commentId, Long currentUserId, RoleEnum role);
}

