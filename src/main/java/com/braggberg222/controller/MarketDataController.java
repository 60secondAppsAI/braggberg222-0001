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

import com.braggberg222.domain.MarketData;
import com.braggberg222.dto.MarketDataDTO;
import com.braggberg222.dto.MarketDataSearchDTO;
import com.braggberg222.dto.MarketDataPageDTO;
import com.braggberg222.service.MarketDataService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/marketData")
@RestController
public class MarketDataController {

	private final static Logger logger = LoggerFactory.getLogger(MarketDataController.class);

	@Autowired
	MarketDataService marketDataService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<MarketData> getAll() {

		List<MarketData> marketDatas = marketDataService.findAll();
		
		return marketDatas;	
	}

	@GetMapping(value = "/{marketDataId}")
	@ResponseBody
	public MarketDataDTO getMarketData(@PathVariable Integer marketDataId) {
		
		return (marketDataService.getMarketDataDTOById(marketDataId));
	}

 	@RequestMapping(value = "/addMarketData", method = RequestMethod.POST)
	public ResponseEntity<?> addMarketData(@RequestBody MarketDataDTO marketDataDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = marketDataService.addMarketData(marketDataDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/marketDatas")
	public ResponseEntity<MarketDataPageDTO> getMarketDatas(MarketDataSearchDTO marketDataSearchDTO) {
 
		return marketDataService.getMarketDatas(marketDataSearchDTO);
	}	

	@RequestMapping(value = "/updateMarketData", method = RequestMethod.POST)
	public ResponseEntity<?> updateMarketData(@RequestBody MarketDataDTO marketDataDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = marketDataService.updateMarketData(marketDataDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
