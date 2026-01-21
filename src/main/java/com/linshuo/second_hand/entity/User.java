package com.linshuo.second_hand.entity;

import com.linshuo.second_hand.entity.enums.RoleEnum;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String phoneNumber;
    private String userName;
    private String userPassword;
    private String avatarUrl;
    private RoleEnum role;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}

