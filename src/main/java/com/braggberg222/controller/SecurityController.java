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

import com.braggberg222.domain.Security;
import com.braggberg222.dto.SecurityDTO;
import com.braggberg222.dto.SecuritySearchDTO;
import com.braggberg222.dto.SecurityPageDTO;
import com.braggberg222.service.SecurityService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/security")
@RestController
public class SecurityController {

	private final static Logger logger = LoggerFactory.getLogger(SecurityController.class);

	@Autowired
	SecurityService securityService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Security> getAll() {

		List<Security> securitys = securityService.findAll();
		
		return securitys;	
	}

	@GetMapping(value = "/{securityId}")
	@ResponseBody
	public SecurityDTO getSecurity(@PathVariable Integer securityId) {
		
		return (securityService.getSecurityDTOById(securityId));
	}

 	@RequestMapping(value = "/addSecurity", method = RequestMethod.POST)
	public ResponseEntity<?> addSecurity(@RequestBody SecurityDTO securityDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = securityService.addSecurity(securityDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/securitys")
	public ResponseEntity<SecurityPageDTO> getSecuritys(SecuritySearchDTO securitySearchDTO) {
 
		return securityService.getSecuritys(securitySearchDTO);
	}	

	@RequestMapping(value = "/updateSecurity", method = RequestMethod.POST)
	public ResponseEntity<?> updateSecurity(@RequestBody SecurityDTO securityDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = securityService.updateSecurity(securityDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
