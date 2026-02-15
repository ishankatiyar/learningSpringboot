package com.ishan.scam.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ishan.scam.dto.ConversionResponseDto;
import com.ishan.scam.dto.ExchangeRateResponse;
import com.ishan.scam.services.CurrencyConversionService;

@Service
public class CurrencyConversionServiceImpl implements CurrencyConversionService {
	
	@Autowired
	private RestTemplate restTemplate;

	private static final String API_KEY = "3cf969b7c47d27fd5ded2708";
	
	@Override
	public ConversionResponseDto convert(String from, String to, Double amount) {

        double rate = getExchangeRate(from, to); 

        double convertedAmount = amount * rate;

        return new ConversionResponseDto(from, to, amount, rate, convertedAmount);
    }

    private double getExchangeRate(String from, String to) {
    	
    	String url = "https://v6.exchangerate-api.com/v6/"
                + API_KEY
                + "/pair/"
                + from
                + "/"
                + to;

        ExchangeRateResponse response =
                restTemplate.getForObject(url, ExchangeRateResponse.class);

        if (response == null || !"success".equals(response.getResult())) {
            throw new RuntimeException("Failed to fetch exchange rate");
        }

        return response.getConversion_rate();
    }

}