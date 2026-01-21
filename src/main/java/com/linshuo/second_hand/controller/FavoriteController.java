package com.linshuo.second_hand.controller;

import com.linshuo.second_hand.common.Result;
import com.linshuo.second_hand.common.enums.ResultCodeEnum;
import com.linshuo.second_hand.entity.dto.ProductListItemVO;
import com.linshuo.second_hand.service.FavoriteService;
import com.linshuo.second_hand.utils.AuthContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 收藏相关接口
 */
@RestController
@RequestMapping("/api/favorite")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    /**
     * 添加收藏
     */
    @PostMapping("/{productId}")
    public Result add(@PathVariable Long productId, HttpServletRequest request) {
        Long userId = AuthContext.getCurrentUserId(request);
        if (userId == null) {
            return Result.error(ResultCodeEnum.USER_NOT_LOGIN);
        }
        try {
            favoriteService.addFavorite(userId, productId);
            return Result.success("收藏成功");
        } catch (IllegalArgumentException e) {
            return Result.error(ResultCodeEnum.PARAM_ERROR.code, e.getMessage());
        } catch (Exception e) {
            return Result.error(ResultCodeEnum.SYSTEM_ERROR.code, "系统异常：" + e.getMessage());
        }
    }

    /**
     * 取消收藏
     */
    @DeleteMapping("/{productId}")
    public Result remove(@PathVariable Long productId, HttpServletRequest request) {
        Long userId = AuthContext.getCurrentUserId(request);
        if (userId == null) {
            return Result.error(ResultCodeEnum.USER_NOT_LOGIN);
        }
        try {
            favoriteService.removeFavorite(userId, productId);
            return Result.success("取消收藏成功");
        } catch (IllegalArgumentException e) {
            return Result.error(ResultCodeEnum.PARAM_ERROR.code, e.getMessage());
        } catch (Exception e) {
            return Result.error(ResultCodeEnum.SYSTEM_ERROR.code, "系统异常：" + e.getMessage());
        }
    }

    /**
     * 我的收藏列表（在售商品）
     */
    @GetMapping("/list")
    public Result list(HttpServletRequest request) {
        Long userId = AuthContext.getCurrentUserId(request);
        if (userId == null) {
            return Result.error(ResultCodeEnum.USER_NOT_LOGIN);
        }
        List<ProductListItemVO> list = favoriteService.listMyFavorites(userId);
        return Result.success(list);
    }
}

