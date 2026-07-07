package com.braggberg222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggberg222.domain.AnalystReport;
import com.braggberg222.dto.AnalystReportDTO;
import com.braggberg222.dto.AnalystReportSearchDTO;
import com.braggberg222.dto.AnalystReportPageDTO;
import com.braggberg222.dto.AnalystReportConvertCriteriaDTO;
import com.braggberg222.service.GenericService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AnalystReportService extends GenericService<AnalystReport, Integer> {

	List<AnalystReport> findAll();

	ResultDTO addAnalystReport(AnalystReportDTO analystReportDTO, RequestDTO requestDTO);

	ResultDTO updateAnalystReport(AnalystReportDTO analystReportDTO, RequestDTO requestDTO);

    Page<AnalystReport> getAllAnalystReports(Pageable pageable);

    Page<AnalystReport> getAllAnalystReports(Specification<AnalystReport> spec, Pageable pageable);

	ResponseEntity<AnalystReportPageDTO> getAnalystReports(AnalystReportSearchDTO analystReportSearchDTO);
	
	List<AnalystReportDTO> convertAnalystReportsToAnalystReportDTOs(List<AnalystReport> analystReports, AnalystReportConvertCriteriaDTO convertCriteria);

	AnalystReportDTO getAnalystReportDTOById(Integer analystReportId);







}





