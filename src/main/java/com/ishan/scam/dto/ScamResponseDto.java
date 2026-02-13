package com.ishan.scam.dto;

import com.ishan.scam.entities.ScamType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScamResponseDto {

    private Long id;
    private String description;
    private ScamType type;
    private Double latitude;
    private Double longitude;
//    private LocalDateTime createdAt;


}
