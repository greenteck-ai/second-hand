package com.linshuo.second_hand.controller;

import com.linshuo.second_hand.common.Result;
import com.linshuo.second_hand.common.enums.ResultCodeEnum;
import com.linshuo.second_hand.entity.dto.CommentCreateDTO;
import com.linshuo.second_hand.entity.dto.CommentVO;
import com.linshuo.second_hand.entity.enums.RoleEnum;
import com.linshuo.second_hand.service.CommentService;
import com.linshuo.second_hand.utils.AuthContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 评论相关接口
 */
@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 发表评论（登录用户）
     */
    @PostMapping("/create")
    public Result create(@RequestBody CommentCreateDTO dto, HttpServletRequest request) {
        Long userId = AuthContext.getCurrentUserId(request);
        if (userId == null) {
            return Result.error(ResultCodeEnum.USER_NOT_LOGIN);
        }
        try {
            if (dto == null || dto.getProductId() == null || dto.getProductId() <= 0) {
                return Result.error(ResultCodeEnum.PARAM_ERROR.code, "商品ID不能为空");
            }
            if (dto.getContent() == null || dto.getContent().isBlank()) {
                return Result.error(ResultCodeEnum.PARAM_ERROR.code, "评论内容不能为空");
            }
            commentService.addComment(dto, userId);
            return Result.success("评论成功");
        } catch (IllegalArgumentException e) {
            return Result.error(ResultCodeEnum.PARAM_ERROR.code, e.getMessage());
        } catch (Exception e) {
            return Result.error(ResultCodeEnum.SYSTEM_ERROR.code, "系统异常：" + e.getMessage());
        }
    }

    /**
     * 获取商品评论树（无需登录）
     */
    @GetMapping("/product/{productId}")
    public Result list(@PathVariable Long productId) {
        List<CommentVO> list = commentService.listByProductId(productId);
        return Result.success(list);
    }

    /**
     * 删除评论：本人、商品主人或管理员
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id, HttpServletRequest request) {
        Long userId = AuthContext.getCurrentUserId(request);
        RoleEnum role = AuthContext.getCurrentUserRole(request);
        if (userId == null) {
            return Result.error(ResultCodeEnum.USER_NOT_LOGIN);
        }
        try {
            commentService.deleteComment(id, userId, role);
            return Result.success("删除成功");
        } catch (IllegalArgumentException e) {
            return Result.error(ResultCodeEnum.PARAM_ERROR.code, e.getMessage());
        } catch (Exception e) {
            return Result.error(ResultCodeEnum.SYSTEM_ERROR.code, "系统异常：" + e.getMessage());
        }
    }
}

