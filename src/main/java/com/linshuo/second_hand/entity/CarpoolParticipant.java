package com.linshuo.second_hand.entity;

import com.linshuo.second_hand.entity.enums.ParticipantStatus;

import java.time.LocalDateTime;

public class CarpoolParticipant {
    private Long id;
    private Long carpoolId;
    private Long userId;
    private ParticipantStatus status;
    private LocalDateTime createTime;


}
