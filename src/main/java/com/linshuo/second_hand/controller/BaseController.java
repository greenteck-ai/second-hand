package com.linshuo.second_hand.controller;

import com.linshuo.second_hand.utils.AuthContext;
import jakarta.servlet.http.HttpServletRequest;

public abstract class BaseController {
    protected Long getCurrentUserId(HttpServletRequest request) {
        Long userId = AuthContext.getCurrentUserId(request);
        if (userId == null) throw new IllegalStateException("用户未登录");
        return userId;
    }
}

