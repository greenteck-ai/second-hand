package com.linshuo.second_hand.controller;

import com.linshuo.second_hand.common.Result;
import com.linshuo.second_hand.entity.dto.LoginDTO;
import com.linshuo.second_hand.entity.dto.RegisterDTO;
import com.linshuo.second_hand.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证控制器，处理登录、注册、登出等认证相关请求
 */
@RestController
@RequestMapping("/api/auth")
public class LoginController {

    @Autowired
    private LoginService loginService;
    // 注入登录服务实现

    /**
     * 用户登录接口
     * @param loginDTO 登录请求参数
     * @return 登录结果，包含token和user信息
     */
    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO) {
        return loginService.login(loginDTO);
    }

    /**
     * 用户注册接口
     * @param registerDTO 注册请求参数
     * @return 注册结果，包含token和user信息（注册后自动登录）
     */
    @PostMapping("/register")
    public Result register(@RequestBody RegisterDTO registerDTO) {
        return loginService.register(registerDTO);
    }

    /**
     * 用户退出登录接口
     * @return 退出结果
     */
    @PostMapping("/logout")
    public Result logout() {
        return loginService.logout();
    }
}