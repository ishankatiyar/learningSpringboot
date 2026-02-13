package com.ishan.scam.services;

import java.util.List;

import com.ishan.scam.dto.CreateScamRequestDto;
import com.ishan.scam.dto.ScamResponseDto;
import com.ishan.scam.dto.ScamStatsDto;

public interface ScamReportService {
	
	public ScamResponseDto createScam(CreateScamRequestDto request);
	
	public List<ScamResponseDto> getAllScams();
	
	public List<ScamStatsDto> getScamStatsDescending();
	
}
