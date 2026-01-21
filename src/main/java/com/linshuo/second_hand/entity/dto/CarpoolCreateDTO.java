package com.linshuo.second_hand.entity.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CarpoolCreateDTO {
    
    private String startLocation;
   
    private String endLocation;
    
    
    private LocalDateTime departureTime;
    
    
    private Integer totalSeats;
    
   
    private String description;
    
    
    private String wechat;
}
