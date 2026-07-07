package com.braggberg222.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggberg222.dao.GenericDAO;
import com.braggberg222.service.GenericService;
import com.braggberg222.service.impl.GenericServiceImpl;
import com.braggberg222.dao.CurrencyDAO;
import com.braggberg222.domain.Currency;
import com.braggberg222.dto.CurrencyDTO;
import com.braggberg222.dto.CurrencySearchDTO;
import com.braggberg222.dto.CurrencyPageDTO;
import com.braggberg222.dto.CurrencyConvertCriteriaDTO;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import com.braggberg222.service.CurrencyService;
import com.braggberg222.util.ControllerUtils;





@Service
public class CurrencyServiceImpl extends GenericServiceImpl<Currency, Integer> implements CurrencyService {

    private final static Logger logger = LoggerFactory.getLogger(CurrencyServiceImpl.class);

	@Autowired
	CurrencyDAO currencyDao;

	


	@Override
	public GenericDAO<Currency, Integer> getDAO() {
		return (GenericDAO<Currency, Integer>) currencyDao;
	}
	
	public List<Currency> findAll () {
		List<Currency> currencys = currencyDao.findAll();
		
		return currencys;	
		
	}

	public ResultDTO addCurrency(CurrencyDTO currencyDTO, RequestDTO requestDTO) {

		Currency currency = new Currency();

		currency.setCurrencyId(currencyDTO.getCurrencyId());


		currency.setCode(currencyDTO.getCode());


		currency.setName(currencyDTO.getName());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		currency = currencyDao.save(currency);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Currency> getAllCurrencys(Pageable pageable) {
		return currencyDao.findAll(pageable);
	}

	public Page<Currency> getAllCurrencys(Specification<Currency> spec, Pageable pageable) {
		return currencyDao.findAll(spec, pageable);
	}

	public ResponseEntity<CurrencyPageDTO> getCurrencys(CurrencySearchDTO currencySearchDTO) {
	
			Integer currencyId = currencySearchDTO.getCurrencyId(); 
 			String code = currencySearchDTO.getCode(); 
 			String name = currencySearchDTO.getName(); 
 			String sortBy = currencySearchDTO.getSortBy();
			String sortOrder = currencySearchDTO.getSortOrder();
			String searchQuery = currencySearchDTO.getSearchQuery();
			Integer page = currencySearchDTO.getPage();
			Integer size = currencySearchDTO.getSize();

	        Specification<Currency> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, currencyId, "currencyId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, code, "code"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("code")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Currency> currencys = this.getAllCurrencys(spec, pageable);
		
		//System.out.println(String.valueOf(currencys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(currencys.getTotalPages()));
		
		List<Currency> currencysList = currencys.getContent();
		
		CurrencyConvertCriteriaDTO convertCriteria = new CurrencyConvertCriteriaDTO();
		List<CurrencyDTO> currencyDTOs = this.convertCurrencysToCurrencyDTOs(currencysList,convertCriteria);
		
		CurrencyPageDTO currencyPageDTO = new CurrencyPageDTO();
		currencyPageDTO.setCurrencys(currencyDTOs);
		currencyPageDTO.setTotalElements(currencys.getTotalElements());
		return ResponseEntity.ok(currencyPageDTO);
	}

	public List<CurrencyDTO> convertCurrencysToCurrencyDTOs(List<Currency> currencys, CurrencyConvertCriteriaDTO convertCriteria) {
		
		List<CurrencyDTO> currencyDTOs = new ArrayList<CurrencyDTO>();
		
		for (Currency currency : currencys) {
			currencyDTOs.add(convertCurrencyToCurrencyDTO(currency,convertCriteria));
		}
		
		return currencyDTOs;

	}
	
	public CurrencyDTO convertCurrencyToCurrencyDTO(Currency currency, CurrencyConvertCriteriaDTO convertCriteria) {
		
		CurrencyDTO currencyDTO = new CurrencyDTO();
		
		currencyDTO.setCurrencyId(currency.getCurrencyId());

	
		currencyDTO.setCode(currency.getCode());

	
		currencyDTO.setName(currency.getName());

	

		
		return currencyDTO;
	}

	public ResultDTO updateCurrency(CurrencyDTO currencyDTO, RequestDTO requestDTO) {
		
		Currency currency = currencyDao.getById(currencyDTO.getCurrencyId());

		currency.setCurrencyId(ControllerUtils.setValue(currency.getCurrencyId(), currencyDTO.getCurrencyId()));

		currency.setCode(ControllerUtils.setValue(currency.getCode(), currencyDTO.getCode()));

		currency.setName(ControllerUtils.setValue(currency.getName(), currencyDTO.getName()));



        currency = currencyDao.save(currency);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CurrencyDTO getCurrencyDTOById(Integer currencyId) {
	
		Currency currency = currencyDao.getById(currencyId);
			
		
		CurrencyConvertCriteriaDTO convertCriteria = new CurrencyConvertCriteriaDTO();
		return(this.convertCurrencyToCurrencyDTO(currency,convertCriteria));
	}







}
