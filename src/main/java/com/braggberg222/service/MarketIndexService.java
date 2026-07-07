package com.braggberg222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggberg222.domain.MarketIndex;
import com.braggberg222.dto.MarketIndexDTO;
import com.braggberg222.dto.MarketIndexSearchDTO;
import com.braggberg222.dto.MarketIndexPageDTO;
import com.braggberg222.dto.MarketIndexConvertCriteriaDTO;
import com.braggberg222.service.GenericService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MarketIndexService extends GenericService<MarketIndex, Integer> {

	List<MarketIndex> findAll();

	ResultDTO addMarketIndex(MarketIndexDTO marketIndexDTO, RequestDTO requestDTO);

	ResultDTO updateMarketIndex(MarketIndexDTO marketIndexDTO, RequestDTO requestDTO);

    Page<MarketIndex> getAllMarketIndexs(Pageable pageable);

    Page<MarketIndex> getAllMarketIndexs(Specification<MarketIndex> spec, Pageable pageable);

	ResponseEntity<MarketIndexPageDTO> getMarketIndexs(MarketIndexSearchDTO marketIndexSearchDTO);
	
	List<MarketIndexDTO> convertMarketIndexsToMarketIndexDTOs(List<MarketIndex> marketIndexs, MarketIndexConvertCriteriaDTO convertCriteria);

	MarketIndexDTO getMarketIndexDTOById(Integer marketIndexId);







}





