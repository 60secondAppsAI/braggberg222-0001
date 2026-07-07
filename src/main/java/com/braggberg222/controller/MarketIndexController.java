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

import com.braggberg222.domain.MarketIndex;
import com.braggberg222.dto.MarketIndexDTO;
import com.braggberg222.dto.MarketIndexSearchDTO;
import com.braggberg222.dto.MarketIndexPageDTO;
import com.braggberg222.service.MarketIndexService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/marketIndex")
@RestController
public class MarketIndexController {

	private final static Logger logger = LoggerFactory.getLogger(MarketIndexController.class);

	@Autowired
	MarketIndexService marketIndexService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<MarketIndex> getAll() {

		List<MarketIndex> marketIndexs = marketIndexService.findAll();
		
		return marketIndexs;	
	}

	@GetMapping(value = "/{marketIndexId}")
	@ResponseBody
	public MarketIndexDTO getMarketIndex(@PathVariable Integer marketIndexId) {
		
		return (marketIndexService.getMarketIndexDTOById(marketIndexId));
	}

 	@RequestMapping(value = "/addMarketIndex", method = RequestMethod.POST)
	public ResponseEntity<?> addMarketIndex(@RequestBody MarketIndexDTO marketIndexDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = marketIndexService.addMarketIndex(marketIndexDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/marketIndexs")
	public ResponseEntity<MarketIndexPageDTO> getMarketIndexs(MarketIndexSearchDTO marketIndexSearchDTO) {
 
		return marketIndexService.getMarketIndexs(marketIndexSearchDTO);
	}	

	@RequestMapping(value = "/updateMarketIndex", method = RequestMethod.POST)
	public ResponseEntity<?> updateMarketIndex(@RequestBody MarketIndexDTO marketIndexDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = marketIndexService.updateMarketIndex(marketIndexDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
