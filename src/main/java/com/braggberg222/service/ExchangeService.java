package com.braggberg222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggberg222.domain.Exchange;
import com.braggberg222.dto.ExchangeDTO;
import com.braggberg222.dto.ExchangeSearchDTO;
import com.braggberg222.dto.ExchangePageDTO;
import com.braggberg222.dto.ExchangeConvertCriteriaDTO;
import com.braggberg222.service.GenericService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ExchangeService extends GenericService<Exchange, Integer> {

	List<Exchange> findAll();

	ResultDTO addExchange(ExchangeDTO exchangeDTO, RequestDTO requestDTO);

	ResultDTO updateExchange(ExchangeDTO exchangeDTO, RequestDTO requestDTO);

    Page<Exchange> getAllExchanges(Pageable pageable);

    Page<Exchange> getAllExchanges(Specification<Exchange> spec, Pageable pageable);

	ResponseEntity<ExchangePageDTO> getExchanges(ExchangeSearchDTO exchangeSearchDTO);
	
	List<ExchangeDTO> convertExchangesToExchangeDTOs(List<Exchange> exchanges, ExchangeConvertCriteriaDTO convertCriteria);

	ExchangeDTO getExchangeDTOById(Integer exchangeId);







}





