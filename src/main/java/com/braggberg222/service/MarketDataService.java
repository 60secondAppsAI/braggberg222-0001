package com.braggberg222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggberg222.domain.MarketData;
import com.braggberg222.dto.MarketDataDTO;
import com.braggberg222.dto.MarketDataSearchDTO;
import com.braggberg222.dto.MarketDataPageDTO;
import com.braggberg222.dto.MarketDataConvertCriteriaDTO;
import com.braggberg222.service.GenericService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MarketDataService extends GenericService<MarketData, Integer> {

	List<MarketData> findAll();

	ResultDTO addMarketData(MarketDataDTO marketDataDTO, RequestDTO requestDTO);

	ResultDTO updateMarketData(MarketDataDTO marketDataDTO, RequestDTO requestDTO);

    Page<MarketData> getAllMarketDatas(Pageable pageable);

    Page<MarketData> getAllMarketDatas(Specification<MarketData> spec, Pageable pageable);

	ResponseEntity<MarketDataPageDTO> getMarketDatas(MarketDataSearchDTO marketDataSearchDTO);
	
	List<MarketDataDTO> convertMarketDatasToMarketDataDTOs(List<MarketData> marketDatas, MarketDataConvertCriteriaDTO convertCriteria);

	MarketDataDTO getMarketDataDTOById(Integer marketDataId);







}





