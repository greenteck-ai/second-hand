package com.linshuo.second_hand.service.impl;

import com.linshuo.second_hand.entity.Comment;
import com.linshuo.second_hand.entity.Product;
import com.linshuo.second_hand.entity.dto.CommentCreateDTO;
import com.linshuo.second_hand.entity.dto.CommentVO;
import com.linshuo.second_hand.entity.enums.ProductStatus;
import com.linshuo.second_hand.entity.enums.RoleEnum;
import com.linshuo.second_hand.mapper.CommentMapper;
import com.linshuo.second_hand.mapper.ProductMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CommentServiceImplTest {

    @Mock
    private CommentMapper commentMapper;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private CommentServiceImpl commentService;

    private CommentCreateDTO commentCreateDTO;
    private Product product;
    private Comment comment;
    private CommentVO commentVO;
    private CommentVO parentCommentVO;

    @BeforeEach
    void setUp() {
        commentCreateDTO = new CommentCreateDTO();
        commentCreateDTO.setProductId(1L);
        commentCreateDTO.setContent("测试评论");

        product = new Product();
        product.setId(1L);
        product.setUserId(100L);
        product.setStatus(ProductStatus.ON_SALE);

        comment = new Comment();
        comment.setId(1L);
        comment.setProductId(1L);
        comment.setUserId(100L);
        comment.setContent("测试评论");
        comment.setParentId(null);
        comment.setReplyToUserId(null);
        comment.setCreateTime(LocalDateTime.now());

        commentVO = new CommentVO();
        commentVO.setId(1L);
        commentVO.setUserId(100L);
        commentVO.setContent("测试评论");
        commentVO.setParentId(null);
        commentVO.setCreateTime(LocalDateTime.now());
        commentVO.setReplies(new ArrayList<>());

        parentCommentVO = new CommentVO();
        parentCommentVO.setId(2L);
        parentCommentVO.setUserId(101L);
        parentCommentVO.setContent("父评论");
        parentCommentVO.setParentId(null);
        parentCommentVO.setCreateTime(LocalDateTime.now());
        parentCommentVO.setReplies(new ArrayList<>());
    }

    @Test
    void addComment_ShouldThrowIllegalArgumentExceptionWhenCommentCreateDTOIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            commentService.addComment(null, 1L);
        });
    }

    @Test
    void addComment_ShouldThrowIllegalArgumentExceptionWhenProductIdIsNull() {
        commentCreateDTO.setProductId(null);
        assertThrows(IllegalArgumentException.class, () -> {
            commentService.addComment(commentCreateDTO, 1L);
        });
    }

    @Test
    void addComment_ShouldThrowIllegalArgumentExceptionWhenContentIsEmpty() {
        commentCreateDTO.setContent("");
        assertThrows(IllegalArgumentException.class, () -> {
            commentService.addComment(commentCreateDTO, 1L);
        });
    }

    @Test
    void addComment_ShouldThrowIllegalArgumentExceptionWhenUserIdIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            commentService.addComment(commentCreateDTO, null);
        });
    }

    @Test
    void addComment_ShouldThrowIllegalArgumentExceptionWhenProductIsNotOnSale() {
        product.setStatus(ProductStatus.SOLD);
        when(productMapper.selectById(anyLong())).thenReturn(product);
        assertThrows(IllegalArgumentException.class, () -> {
            commentService.addComment(commentCreateDTO, 1L);
        });
    }





    @Test
    void listByProductId_ShouldReturnEmptyListWhenProductIdIsNull() {
        List<CommentVO> result = commentService.listByProductId(null);
        assertTrue(result.isEmpty());
    }



    @Test
    void deleteComment_ShouldThrowIllegalArgumentExceptionWhenCommentIdIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            commentService.deleteComment(null, 1L, RoleEnum.USER);
        });
    }

    @Test
    void deleteComment_ShouldThrowIllegalArgumentExceptionWhenCurrentUserIdIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            commentService.deleteComment(1L, null, RoleEnum.USER);
        });
    }

    @Test
    void deleteComment_ShouldThrowIllegalArgumentExceptionWhenCommentDoesNotExist() {
        when(commentMapper.selectById(anyLong())).thenReturn(null);
        assertThrows(IllegalArgumentException.class, () -> {
            commentService.deleteComment(1L, 100L, RoleEnum.USER);
        });
    }

    @Test
    void deleteComment_ShouldThrowIllegalArgumentExceptionWhenUserRoleIsNotAdminOrOwnerOrSelf() {
        when(commentMapper.selectById(anyLong())).thenReturn(comment);
        when(productMapper.selectById(anyLong())).thenReturn(product);
        assertThrows(IllegalArgumentException.class, () -> {
            commentService.deleteComment(1L, 101L, RoleEnum.USER);
        });
    }

    @Test
    void deleteComment_ShouldDeleteCommentAndItsDescendantsWhenUserRoleIsAdmin() {
        when(commentMapper.selectById(anyLong())).thenReturn(comment);
        when(productMapper.selectById(anyLong())).thenReturn(product);
        List<Comment> allComments = new ArrayList<>();
        allComments.add(comment);
        when(commentMapper.selectByProductIdRaw(anyLong())).thenReturn(allComments);

        commentService.deleteComment(1L, 1L, RoleEnum.ADMIN);

        verify(commentMapper).deleteByIds(anyList());
    }

    @Test
    void deleteComment_ShouldDeleteCommentAndItsDescendantsWhenUserRoleIsOwner() {
        when(commentMapper.selectById(anyLong())).thenReturn(comment);
        when(productMapper.selectById(anyLong())).thenReturn(product);
        List<Comment> allComments = new ArrayList<>();
        allComments.add(comment);
        when(commentMapper.selectByProductIdRaw(anyLong())).thenReturn(allComments);

        commentService.deleteComment(1L, 100L, RoleEnum.USER);

        verify(commentMapper).deleteByIds(anyList());
    }

    @Test
    void deleteComment_ShouldDeleteCommentAndItsDescendantsWhenUserRoleIsSelf() {
        when(commentMapper.selectById(anyLong())).thenReturn(comment);
        when(productMapper.selectById(anyLong())).thenReturn(product);
        List<Comment> allComments = new ArrayList<>();
        allComments.add(comment);
        when(commentMapper.selectByProductIdRaw(anyLong())).thenReturn(allComments);

        commentService.deleteComment(1L, 100L, RoleEnum.USER);

        verify(commentMapper).deleteByIds(anyList());
    }
}

