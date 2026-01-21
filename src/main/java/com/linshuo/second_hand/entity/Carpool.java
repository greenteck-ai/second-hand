package com.linshuo.second_hand.entity;

import com.linshuo.second_hand.entity.enums.CarpoolStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Carpool {
    private Long id;
    private Long userId;
    private String startLocation;
    private String endLocation;
    private LocalDateTime departureTime;
    private Integer totalSeats;
    private Integer availableSeats;
    private String description;
    private String wechat;
    private CarpoolStatus status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
