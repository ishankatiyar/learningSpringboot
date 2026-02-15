package com.ishan.scam.services;

import com.ishan.scam.dto.ConversionResponseDto;

public interface CurrencyConversionService {
	public ConversionResponseDto convert(String from, String to, Double amount);
	
}
