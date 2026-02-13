package com.ishan.scam.dto;

import com.ishan.scam.entities.ScamType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateScamRequestDto {

    @NotBlank
    @Size(min = 10, max = 500)
    private String description;

    @NotNull
    private ScamType type;

    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;


}
