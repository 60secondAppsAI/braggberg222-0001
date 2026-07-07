package com.braggberg222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggberg222.domain.EconomyIndicator;
import com.braggberg222.dto.EconomyIndicatorDTO;
import com.braggberg222.dto.EconomyIndicatorSearchDTO;
import com.braggberg222.dto.EconomyIndicatorPageDTO;
import com.braggberg222.dto.EconomyIndicatorConvertCriteriaDTO;
import com.braggberg222.service.GenericService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface EconomyIndicatorService extends GenericService<EconomyIndicator, Integer> {

	List<EconomyIndicator> findAll();

	ResultDTO addEconomyIndicator(EconomyIndicatorDTO economyIndicatorDTO, RequestDTO requestDTO);

	ResultDTO updateEconomyIndicator(EconomyIndicatorDTO economyIndicatorDTO, RequestDTO requestDTO);

    Page<EconomyIndicator> getAllEconomyIndicators(Pageable pageable);

    Page<EconomyIndicator> getAllEconomyIndicators(Specification<EconomyIndicator> spec, Pageable pageable);

	ResponseEntity<EconomyIndicatorPageDTO> getEconomyIndicators(EconomyIndicatorSearchDTO economyIndicatorSearchDTO);
	
	List<EconomyIndicatorDTO> convertEconomyIndicatorsToEconomyIndicatorDTOs(List<EconomyIndicator> economyIndicators, EconomyIndicatorConvertCriteriaDTO convertCriteria);

	EconomyIndicatorDTO getEconomyIndicatorDTOById(Integer economyIndicatorId);







}





