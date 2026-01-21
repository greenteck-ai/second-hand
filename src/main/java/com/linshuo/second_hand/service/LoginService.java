package com.linshuo.second_hand.service;

import com.linshuo.second_hand.common.Result;
import com.linshuo.second_hand.entity.dto.LoginDTO;
import com.linshuo.second_hand.entity.dto.RegisterDTO;
import org.springframework.stereotype.Service;


/**
 * 认证服务接口
 */

public interface LoginService {
    /**
     * 用户登录
     * @param loginDTO 登录请求参数
     * @return 登录结果
     */
    Result login(LoginDTO loginDTO);

    /**
     * 用户注册
     * @param registerDTO 注册请求参数
     * @return 注册结果
     */
    Result register(RegisterDTO registerDTO);

    /**
     * 用户退出登录
     * @return 退出结果
     */
    Result logout();
}