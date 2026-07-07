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

import com.braggberg222.domain.Currency;
import com.braggberg222.dto.CurrencyDTO;
import com.braggberg222.dto.CurrencySearchDTO;
import com.braggberg222.dto.CurrencyPageDTO;
import com.braggberg222.service.CurrencyService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/currency")
@RestController
public class CurrencyController {

	private final static Logger logger = LoggerFactory.getLogger(CurrencyController.class);

	@Autowired
	CurrencyService currencyService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Currency> getAll() {

		List<Currency> currencys = currencyService.findAll();
		
		return currencys;	
	}

	@GetMapping(value = "/{currencyId}")
	@ResponseBody
	public CurrencyDTO getCurrency(@PathVariable Integer currencyId) {
		
		return (currencyService.getCurrencyDTOById(currencyId));
	}

 	@RequestMapping(value = "/addCurrency", method = RequestMethod.POST)
	public ResponseEntity<?> addCurrency(@RequestBody CurrencyDTO currencyDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = currencyService.addCurrency(currencyDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/currencys")
	public ResponseEntity<CurrencyPageDTO> getCurrencys(CurrencySearchDTO currencySearchDTO) {
 
		return currencyService.getCurrencys(currencySearchDTO);
	}	

	@RequestMapping(value = "/updateCurrency", method = RequestMethod.POST)
	public ResponseEntity<?> updateCurrency(@RequestBody CurrencyDTO currencyDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = currencyService.updateCurrency(currencyDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
