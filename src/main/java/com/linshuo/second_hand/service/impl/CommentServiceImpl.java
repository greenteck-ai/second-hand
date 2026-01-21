package com.linshuo.second_hand.service.impl;

import com.linshuo.second_hand.entity.Comment;
import com.linshuo.second_hand.entity.Product;
import com.linshuo.second_hand.entity.dto.CommentCreateDTO;
import com.linshuo.second_hand.entity.dto.CommentVO;
import com.linshuo.second_hand.entity.enums.ProductStatus;
import com.linshuo.second_hand.entity.enums.RoleEnum;
import com.linshuo.second_hand.mapper.CommentMapper;
import com.linshuo.second_hand.mapper.ProductMapper;
import com.linshuo.second_hand.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private ProductMapper productMapper;

    @Override
    @Transactional
    public void addComment(CommentCreateDTO dto, Long userId) {
        if (dto == null || dto.getProductId() == null || !StringUtils.hasText(dto.getContent())) {
            throw new IllegalArgumentException("评论内容或商品ID不能为空");
        }
        if (userId == null) {
            throw new IllegalArgumentException("未登录用户无法发表评论");
        }

        // 校验商品存在且在售
        Product product = productMapper.selectById(dto.getProductId());
        if (product == null) {
            throw new IllegalArgumentException("商品不存在");
        }
        if (product.getStatus() != ProductStatus.ON_SALE) {
            throw new IllegalArgumentException("商品未在售，无法评论");
        }

        Comment comment = new Comment();
        comment.setProductId(dto.getProductId());
        comment.setUserId(userId);
        comment.setContent(dto.getContent());
        comment.setParentId(dto.getParentId() == null || dto.getParentId() == 0 ? null : dto.getParentId().longValue());
        comment.setReplyToUserId(null); // 如果需要被回复用户，可扩展 DTO
        comment.setCreateTime(LocalDateTime.now());

        commentMapper.insert(comment);
    }

    @Override
    public List<CommentVO> listByProductId(Long productId) {
        if (productId == null) {
            return List.of();
        }
        List<CommentVO> flat = commentMapper.selectByProductIdWithUser(productId);
        if (flat == null || flat.isEmpty()) {
            return List.of();
        }

        // 构建树
        Map<Long, CommentVO> map = flat.stream().collect(Collectors.toMap(CommentVO::getId, c -> c));
        List<CommentVO> roots = new ArrayList<>();
        for (CommentVO vo : flat) {
            Long parentId = vo.getParentId();
            if (parentId == null || parentId == 0) {
                roots.add(vo);
            } else {
                CommentVO parent = map.get(parentId);
                if (parent != null) {
                    parent.getReplies().add(vo);
                } else {
                    // 父节点缺失时作为根返回，避免丢数据
                    roots.add(vo);
                }
            }
        }
        return roots;
    }

    @Override
    @Transactional
    public void deleteComment(Long commentId, Long currentUserId, RoleEnum role) {
        if (commentId == null || currentUserId == null) {
            throw new IllegalArgumentException("参数错误");
        }
        Comment target = commentMapper.selectById(commentId);
        if (target == null) {
            throw new IllegalArgumentException("评论不存在");
        }

        // 查询商品，判断权限
        Product product = productMapper.selectById(target.getProductId());
        if (product == null) {
            throw new IllegalArgumentException("关联商品不存在");
        }
        boolean isOwner = product.getUserId() != null && product.getUserId().equals(currentUserId);
        boolean isAdmin = role != null && role == RoleEnum.ADMIN;
        boolean isSelf = target.getUserId() != null && target.getUserId().equals(currentUserId);
        if (!(isSelf || isOwner || isAdmin)) {
            throw new IllegalArgumentException("无权删除该评论");
        }

        // 删除该评论及其子孙节点
        List<Comment> all = commentMapper.selectByProductIdRaw(target.getProductId());
        Set<Long> toDelete = new HashSet<>();
        collectDescendants(commentId, all, toDelete);
        if (!toDelete.isEmpty()) {
            commentMapper.deleteByIds(new ArrayList<>(toDelete));
        }
    }

    private void collectDescendants(Long rootId, List<Comment> all, Set<Long> bucket) {
        bucket.add(rootId);
        for (Comment c : all) {
            if (c.getParentId() != null && c.getParentId().equals(rootId)) {
                collectDescendants(c.getId(), all, bucket);
            }
        }
    }
}

