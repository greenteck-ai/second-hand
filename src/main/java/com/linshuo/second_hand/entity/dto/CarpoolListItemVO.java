package com.linshuo.second_hand.entity.dto;

import com.linshuo.second_hand.entity.enums.CarpoolStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CarpoolListItemVO {
    private Long id;
    private Long userId;
    private String userName;
    private String avatarUrl;
    private String startLocation;
    private String endLocation;
    private LocalDateTime departureTime;
    private Integer totalSeats;
    private Integer availableSeats;
    private String description;
    private CarpoolStatus status;
    private LocalDateTime createTime;
}
