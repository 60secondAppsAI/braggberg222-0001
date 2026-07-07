package com.braggberg222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggberg222.domain.Currency;
import com.braggberg222.dto.CurrencyDTO;
import com.braggberg222.dto.CurrencySearchDTO;
import com.braggberg222.dto.CurrencyPageDTO;
import com.braggberg222.dto.CurrencyConvertCriteriaDTO;
import com.braggberg222.service.GenericService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CurrencyService extends GenericService<Currency, Integer> {

	List<Currency> findAll();

	ResultDTO addCurrency(CurrencyDTO currencyDTO, RequestDTO requestDTO);

	ResultDTO updateCurrency(CurrencyDTO currencyDTO, RequestDTO requestDTO);

    Page<Currency> getAllCurrencys(Pageable pageable);

    Page<Currency> getAllCurrencys(Specification<Currency> spec, Pageable pageable);

	ResponseEntity<CurrencyPageDTO> getCurrencys(CurrencySearchDTO currencySearchDTO);
	
	List<CurrencyDTO> convertCurrencysToCurrencyDTOs(List<Currency> currencys, CurrencyConvertCriteriaDTO convertCriteria);

	CurrencyDTO getCurrencyDTOById(Integer currencyId);







}





