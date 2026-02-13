package com.ishan.scam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

//import java.util.List;
import com.ishan.scam.entities.ScamReport;

public interface ScamReportRepository extends JpaRepository< ScamReport, Long> {
	
	@Query("SELECT s.type, COUNT(s) FROM ScamReport s GROUP BY s.type")
    List<Object[]> countScamsByType();

}

