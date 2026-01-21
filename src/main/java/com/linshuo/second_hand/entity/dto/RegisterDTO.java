package com.linshuo.second_hand.entity.dto;

/**
 * 注册请求数据传输对象
 */
public class RegisterDTO {
    private String username;  // 用户名（昵称）
    private String password;  // 密码
    private String email;    // 邮箱（可选）

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

