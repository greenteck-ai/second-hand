package com.linshuo.second_hand.entity.dto;

import com.linshuo.second_hand.entity.enums.CarpoolStatus;
import com.linshuo.second_hand.entity.enums.ParticipantStatus;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MyCarpoolVO {
    private Long id;
    private String startLocation;
    private String endLocation;
    private LocalDateTime departureTime;
    private Integer totalSeats;
    private Integer availableSeats;
    private String description;
    private String wechat;
    private CarpoolStatus carpoolStatus;
    private ParticipantStatus myParticipantStatus;
    private LocalDateTime createTime;
    private List<CarpoolParticipantDTO> participants;
}
