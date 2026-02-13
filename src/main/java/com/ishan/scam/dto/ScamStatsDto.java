package com.ishan.scam.dto;

import com.ishan.scam.entities.ScamType;

public class ScamStatsDto {

    private ScamType type;
    private Long count;

    public ScamStatsDto(ScamType type, Long count) {
        this.type = type;
        this.count = count;
    }

    public ScamType getType() {
        return type;
    }

    public Long getCount() {
        return count;
    }
}
