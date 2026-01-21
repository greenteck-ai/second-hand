package com.linshuo.second_hand.entity.dto;

/**
 * 用户信息响应DTO（不包含敏感信息）
 */
public class UserVO {
    private String id;
    private String username;
    private String avatarUrl;

    public UserVO() {
    }

    public UserVO(String id, String username, String avatarUrl) {
        this.id = id;
        this.username = username;
        this.avatarUrl = avatarUrl;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }
}

