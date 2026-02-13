package com.ishan.scam.serviceImpl;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ishan.scam.dto.CreateScamRequestDto;
import com.ishan.scam.dto.ScamResponseDto;
import com.ishan.scam.dto.ScamStatsDto;
import com.ishan.scam.entities.ScamReport;
import com.ishan.scam.entities.ScamType;
import com.ishan.scam.repository.ScamReportRepository;
//import com.ishan.scam.services.CreateScamRequest;
import com.ishan.scam.services.ScamReportService;

@Service
public class ScamReportServiceImpl implements ScamReportService{
	
	 private final ScamReportRepository repository;

	 public ScamReportServiceImpl(ScamReportRepository repository) {
	        this.repository = repository;
	 }

	@Override
	public ScamResponseDto createScam(CreateScamRequestDto request) {
		ScamReport scam = new ScamReport();
        scam.setDescription(request.getDescription());
        scam.setType(request.getType());
        scam.setLatitude(request.getLatitude());
        scam.setLongitude(request.getLongitude());

        ScamReport saved = repository.save(scam);

        return mapToDto(saved);
	}

	@Override
	public List<ScamResponseDto> getAllScams() {
		return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
	}
	
	 private ScamResponseDto mapToDto(ScamReport scam) {
	        ScamResponseDto dto = new ScamResponseDto();
	        dto.setId(scam.getId());
	        dto.setDescription(scam.getDescription());
	        dto.setType(scam.getType());
	        dto.setLatitude(scam.getLatitude());
	        dto.setLongitude(scam.getLongitude());
//	        dto.setCreatedAt(scam.getCreatedAt());
	        return dto;
	    }
	 
	 public List<ScamStatsDto> getScamStatsDescending() {

		    List<Object[]> results = repository.countScamsByType();

//		     Step 1: Put all enum values with 0
		    Map<ScamType, Long> counts = new EnumMap<>(ScamType.class);

		    for (ScamType type : ScamType.values()) {
		        counts.put(type, 0L);
		    }

		    // Step 2: Override with actual DB counts
		    for (Object[] row : results) {
		        ScamType type = (ScamType) row[0];
		        Long count = (Long) row[1];
		        counts.put(type, count);
		    }

		    // Step 3: Convert to list & sort descending
		    return counts.entrySet()
		            .stream()
		            .map(entry -> new ScamStatsDto(entry.getKey(), entry.getValue()))
		            .sorted((a, b) -> Long.compare(b.getCount(), a.getCount()))
		            .toList();
		}

	

}
