package com.ishan.scam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ConversionResponseDto {

    private String fromCurrency;
    private String toCurrency;
    private Double originalAmount;
    private Double exchangeRate;
    private Double convertedAmount;

    // constructor, getters, setters
}
