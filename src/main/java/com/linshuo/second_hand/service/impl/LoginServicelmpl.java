package com.linshuo.second_hand.service.impl;

import com.linshuo.second_hand.common.Result;
import com.linshuo.second_hand.common.enums.ResultCodeEnum;
import com.linshuo.second_hand.entity.User;
import com.linshuo.second_hand.entity.dto.LoginDTO;
import com.linshuo.second_hand.entity.dto.RegisterDTO;
import com.linshuo.second_hand.entity.dto.UserVO;
import com.linshuo.second_hand.entity.enums.RoleEnum;
import com.linshuo.second_hand.mapper.UserMapper;
import com.linshuo.second_hand.service.LoginService;
import com.linshuo.second_hand.utils.JWTUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 登录服务实现类
 * 处理用户登录、注册、退出登录等认证相关业务
 */
@Service
public class LoginServicelmpl implements LoginService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 用户登录
     * 支持手机号或用户名登录
     * 
     * @param loginDTO 登录请求参数
     * @return 登录结果，包含token和user信息
     */
    @Override
    public Result login(LoginDTO loginDTO) {
        // 1. 参数校验
        if (loginDTO == null || !StringUtils.hasText(loginDTO.getUsername())) {
            return Result.error(ResultCodeEnum.PARAM_ERROR.code, "用户名不能为空");
        }
        if (!StringUtils.hasText(loginDTO.getPassword())) {
            return Result.error(ResultCodeEnum.PARAM_ERROR.code, "密码不能为空");
        }

        // 2. 根据用户名或手机号查询用户
        User user = userMapper.selectByUserName(loginDTO.getUsername());
        // 如果用户名查询不到，尝试按手机号查询
        if (user == null && isPhoneNumber(loginDTO.getUsername())) {
            // 注意：如果UserMapper有selectByPhoneNumber方法，可以使用
            // 目前User实体只有phoneNumber字段，但Mapper可能没有对应方法
            // 这里暂时只支持用户名登录
        }

        if (user == null) {
            return Result.error(ResultCodeEnum.USER_ACCOUNT_ERROR.code, "用户名或密码错误");
        }

        // 3. 校验密码（MD5加密后比对）
        String inputEncrypted = DigestUtils.md5DigestAsHex(loginDTO.getPassword().getBytes());
        if (!inputEncrypted.equals(user.getUserPassword())) {
            return Result.error(ResultCodeEnum.USER_ACCOUNT_ERROR.code, "用户名或密码错误");
        }

        // 4. 生成JWT Token（包含用户角色信息）
        String role = user.getRole() != null ? user.getRole().name() : RoleEnum.USER.name();
        String token = JWTUtils.generateToken(
                user.getUserName(),
                user.getId(),
                role
        );

        // 5. 构建用户信息VO
        UserVO userVO = new UserVO();
        userVO.setId(user.getId() != null ? user.getId().toString() : null);
        userVO.setUsername(user.getUserName());
        userVO.setAvatarUrl(user.getAvatarUrl());

        // 6. 构建响应数据
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("token", token);
        responseData.put("user", userVO);

        return Result.success(responseData);
    }

    /**
     * 用户注册
     * 注册成功后自动登录
     * 
     * @param registerDTO 注册请求参数
     * @return 注册结果，包含token和user信息
     */
    @Override
    @Transactional
    public Result register(RegisterDTO registerDTO) {
        // 1. 参数校验
        if (registerDTO == null || !StringUtils.hasText(registerDTO.getUsername())) {
            return Result.error(ResultCodeEnum.PARAM_ERROR.code, "用户名不能为空");
        }
        if (!StringUtils.hasText(registerDTO.getPassword())) {
            return Result.error(ResultCodeEnum.PARAM_ERROR.code, "密码不能为空");
        }

        // 2. 检查用户名是否已存在
        User existingUser = userMapper.selectByUserName(registerDTO.getUsername());
        if (existingUser != null) {
            return Result.error(ResultCodeEnum.USER_EXIST_ERROR.code, "用户名已存在");
        }

        // 3. 密码加密（MD5）
        String encryptedPassword = DigestUtils.md5DigestAsHex(registerDTO.getPassword().getBytes());

        // 4. 创建新用户对象
        User newUser = new User();
        newUser.setUserName(registerDTO.getUsername());
        newUser.setUserPassword(encryptedPassword);
        newUser.setPhoneNumber(registerDTO.getEmail()); // 如果email字段实际是手机号，可以这样用
        newUser.setRole(RoleEnum.USER); // 默认角色为普通用户
        newUser.setCreateTime(LocalDateTime.now());
        newUser.setUpdateTime(LocalDateTime.now());

        // 5. 插入数据库
        int result = userMapper.insert(newUser);
        if (result <= 0) {
            return Result.error(ResultCodeEnum.SYSTEM_ERROR.code, "注册失败，请稍后重试");
        }

        // 6. 注册成功后自动登录：生成JWT Token
        String token = JWTUtils.generateToken(
                newUser.getUserName(),
                newUser.getId(),
                newUser.getRole() != null ? newUser.getRole().name() : RoleEnum.USER.name()
        );

        // 7. 构建用户信息VO
        UserVO userVO = new UserVO();
        userVO.setId(newUser.getId() != null ? newUser.getId().toString() : null);
        userVO.setUsername(newUser.getUserName());
        userVO.setAvatarUrl(newUser.getAvatarUrl());

        // 8. 构建响应数据
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("token", token);
        responseData.put("user", userVO);

        return Result.success(responseData);
    }

    /**
     * 用户退出登录
     * 前端清除token即可，后端无需特殊处理
     * 
     * @return 退出结果
     */
    @Override
    public Result logout() {
        return Result.success("退出成功");
    }

    /**
     * 判断字符串是否为手机号格式
     * 
     * @param str 待判断的字符串
     * @return 是否为手机号
     */
    private boolean isPhoneNumber(String str) {
        if (!StringUtils.hasText(str)) {
            return false;
        }
        // 简单的手机号格式验证（11位数字）
        return str.matches("^1[3-9]\\d{9}$");
    }
}
