package com.ishan.scam.dto;

public class ExchangeRateResponse {

    private String result;
    private double conversion_rate;

    public String getResult() {
        return result;
    }

    public double getConversion_rate() {
        return conversion_rate;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public void setConversion_rate(double conversion_rate) {
        this.conversion_rate = conversion_rate;
    }
}
