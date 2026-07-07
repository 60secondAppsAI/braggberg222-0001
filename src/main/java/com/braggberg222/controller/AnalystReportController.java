package com.braggberg222.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggberg222.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggberg222.domain.AnalystReport;
import com.braggberg222.dto.AnalystReportDTO;
import com.braggberg222.dto.AnalystReportSearchDTO;
import com.braggberg222.dto.AnalystReportPageDTO;
import com.braggberg222.service.AnalystReportService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/analystReport")
@RestController
public class AnalystReportController {

	private final static Logger logger = LoggerFactory.getLogger(AnalystReportController.class);

	@Autowired
	AnalystReportService analystReportService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AnalystReport> getAll() {

		List<AnalystReport> analystReports = analystReportService.findAll();
		
		return analystReports;	
	}

	@GetMapping(value = "/{analystReportId}")
	@ResponseBody
	public AnalystReportDTO getAnalystReport(@PathVariable Integer analystReportId) {
		
		return (analystReportService.getAnalystReportDTOById(analystReportId));
	}

 	@RequestMapping(value = "/addAnalystReport", method = RequestMethod.POST)
	public ResponseEntity<?> addAnalystReport(@RequestBody AnalystReportDTO analystReportDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = analystReportService.addAnalystReport(analystReportDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/analystReports")
	public ResponseEntity<AnalystReportPageDTO> getAnalystReports(AnalystReportSearchDTO analystReportSearchDTO) {
 
		return analystReportService.getAnalystReports(analystReportSearchDTO);
	}	

	@RequestMapping(value = "/updateAnalystReport", method = RequestMethod.POST)
	public ResponseEntity<?> updateAnalystReport(@RequestBody AnalystReportDTO analystReportDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = analystReportService.updateAnalystReport(analystReportDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
