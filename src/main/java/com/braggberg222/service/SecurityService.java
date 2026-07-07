package com.braggberg222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggberg222.domain.Security;
import com.braggberg222.dto.SecurityDTO;
import com.braggberg222.dto.SecuritySearchDTO;
import com.braggberg222.dto.SecurityPageDTO;
import com.braggberg222.dto.SecurityConvertCriteriaDTO;
import com.braggberg222.service.GenericService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SecurityService extends GenericService<Security, Integer> {

	List<Security> findAll();

	ResultDTO addSecurity(SecurityDTO securityDTO, RequestDTO requestDTO);

	ResultDTO updateSecurity(SecurityDTO securityDTO, RequestDTO requestDTO);

    Page<Security> getAllSecuritys(Pageable pageable);

    Page<Security> getAllSecuritys(Specification<Security> spec, Pageable pageable);

	ResponseEntity<SecurityPageDTO> getSecuritys(SecuritySearchDTO securitySearchDTO);
	
	List<SecurityDTO> convertSecuritysToSecurityDTOs(List<Security> securitys, SecurityConvertCriteriaDTO convertCriteria);

	SecurityDTO getSecurityDTOById(Integer securityId);







}





