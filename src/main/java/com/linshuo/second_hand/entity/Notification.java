package com.linshuo.second_hand.entity;

import com.linshuo.second_hand.entity.enums.NotificationType;

import java.time.LocalDateTime;

public class Notification {
    private Long id;
    private Long userId;
    private NotificationType type;
    private Long relatedId;
    private String content;
    private boolean isRead;
    private LocalDateTime createTime;
}
