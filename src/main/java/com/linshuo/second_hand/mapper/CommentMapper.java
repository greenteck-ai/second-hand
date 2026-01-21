package com.linshuo.second_hand.mapper;

import com.linshuo.second_hand.entity.Comment;
import com.linshuo.second_hand.entity.dto.CommentVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CommentMapper {

    int insert(Comment comment);

    Comment selectById(@Param("id") Long id);

    /**
     * 查询指定商品下的所有评论，带用户信息（用于构建树）
     */
    List<CommentVO> selectByProductIdWithUser(@Param("productId") Long productId);

    /**
     * 查询指定商品下的所有评论（仅id/parentId等，用于删除时构建子树）
     */
    List<Comment> selectByProductIdRaw(@Param("productId") Long productId);

    /**
     * 批量删除评论
     */
    int deleteByIds(@Param("ids") List<Long> ids);
}

