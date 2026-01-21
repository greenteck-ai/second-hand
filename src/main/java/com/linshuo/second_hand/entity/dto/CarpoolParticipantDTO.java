package com.linshuo.second_hand.entity.dto;

import com.linshuo.second_hand.entity.enums.ParticipantStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CarpoolParticipantDTO {
    private Long id;
    private Long carpoolId;
    private Long userId;
    private String userName;
    private String avatarUrl;
    private ParticipantStatus status;
    private LocalDateTime createTime;
}
