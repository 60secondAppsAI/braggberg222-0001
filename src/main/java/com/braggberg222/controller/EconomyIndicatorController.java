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

import com.braggberg222.domain.EconomyIndicator;
import com.braggberg222.dto.EconomyIndicatorDTO;
import com.braggberg222.dto.EconomyIndicatorSearchDTO;
import com.braggberg222.dto.EconomyIndicatorPageDTO;
import com.braggberg222.service.EconomyIndicatorService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/economyIndicator")
@RestController
public class EconomyIndicatorController {

	private final static Logger logger = LoggerFactory.getLogger(EconomyIndicatorController.class);

	@Autowired
	EconomyIndicatorService economyIndicatorService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<EconomyIndicator> getAll() {

		List<EconomyIndicator> economyIndicators = economyIndicatorService.findAll();
		
		return economyIndicators;	
	}

	@GetMapping(value = "/{economyIndicatorId}")
	@ResponseBody
	public EconomyIndicatorDTO getEconomyIndicator(@PathVariable Integer economyIndicatorId) {
		
		return (economyIndicatorService.getEconomyIndicatorDTOById(economyIndicatorId));
	}

 	@RequestMapping(value = "/addEconomyIndicator", method = RequestMethod.POST)
	public ResponseEntity<?> addEconomyIndicator(@RequestBody EconomyIndicatorDTO economyIndicatorDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = economyIndicatorService.addEconomyIndicator(economyIndicatorDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/economyIndicators")
	public ResponseEntity<EconomyIndicatorPageDTO> getEconomyIndicators(EconomyIndicatorSearchDTO economyIndicatorSearchDTO) {
 
		return economyIndicatorService.getEconomyIndicators(economyIndicatorSearchDTO);
	}	

	@RequestMapping(value = "/updateEconomyIndicator", method = RequestMethod.POST)
	public ResponseEntity<?> updateEconomyIndicator(@RequestBody EconomyIndicatorDTO economyIndicatorDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = economyIndicatorService.updateEconomyIndicator(economyIndicatorDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
