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
import com.braggberg222.dao.MarketDataDAO;
import com.braggberg222.domain.MarketData;
import com.braggberg222.dto.MarketDataDTO;
import com.braggberg222.dto.MarketDataSearchDTO;
import com.braggberg222.dto.MarketDataPageDTO;
import com.braggberg222.dto.MarketDataConvertCriteriaDTO;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import com.braggberg222.service.MarketDataService;
import com.braggberg222.util.ControllerUtils;





@Service
public class MarketDataServiceImpl extends GenericServiceImpl<MarketData, Integer> implements MarketDataService {

    private final static Logger logger = LoggerFactory.getLogger(MarketDataServiceImpl.class);

	@Autowired
	MarketDataDAO marketDataDao;

	


	@Override
	public GenericDAO<MarketData, Integer> getDAO() {
		return (GenericDAO<MarketData, Integer>) marketDataDao;
	}
	
	public List<MarketData> findAll () {
		List<MarketData> marketDatas = marketDataDao.findAll();
		
		return marketDatas;	
		
	}

	public ResultDTO addMarketData(MarketDataDTO marketDataDTO, RequestDTO requestDTO) {

		MarketData marketData = new MarketData();

		marketData.setMarketDataId(marketDataDTO.getMarketDataId());


		marketData.setSymbol(marketDataDTO.getSymbol());


		marketData.setName(marketDataDTO.getName());


		marketData.setPrice(marketDataDTO.getPrice());


		marketData.setCurrency(marketDataDTO.getCurrency());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		marketData = marketDataDao.save(marketData);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<MarketData> getAllMarketDatas(Pageable pageable) {
		return marketDataDao.findAll(pageable);
	}

	public Page<MarketData> getAllMarketDatas(Specification<MarketData> spec, Pageable pageable) {
		return marketDataDao.findAll(spec, pageable);
	}

	public ResponseEntity<MarketDataPageDTO> getMarketDatas(MarketDataSearchDTO marketDataSearchDTO) {
	
			Integer marketDataId = marketDataSearchDTO.getMarketDataId(); 
 			String symbol = marketDataSearchDTO.getSymbol(); 
 			String name = marketDataSearchDTO.getName(); 
  			String currency = marketDataSearchDTO.getCurrency(); 
 			String sortBy = marketDataSearchDTO.getSortBy();
			String sortOrder = marketDataSearchDTO.getSortOrder();
			String searchQuery = marketDataSearchDTO.getSearchQuery();
			Integer page = marketDataSearchDTO.getPage();
			Integer size = marketDataSearchDTO.getSize();

	        Specification<MarketData> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, marketDataId, "marketDataId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, symbol, "symbol"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, currency, "currency"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("symbol")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("currency")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<MarketData> marketDatas = this.getAllMarketDatas(spec, pageable);
		
		//System.out.println(String.valueOf(marketDatas.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(marketDatas.getTotalPages()));
		
		List<MarketData> marketDatasList = marketDatas.getContent();
		
		MarketDataConvertCriteriaDTO convertCriteria = new MarketDataConvertCriteriaDTO();
		List<MarketDataDTO> marketDataDTOs = this.convertMarketDatasToMarketDataDTOs(marketDatasList,convertCriteria);
		
		MarketDataPageDTO marketDataPageDTO = new MarketDataPageDTO();
		marketDataPageDTO.setMarketDatas(marketDataDTOs);
		marketDataPageDTO.setTotalElements(marketDatas.getTotalElements());
		return ResponseEntity.ok(marketDataPageDTO);
	}

	public List<MarketDataDTO> convertMarketDatasToMarketDataDTOs(List<MarketData> marketDatas, MarketDataConvertCriteriaDTO convertCriteria) {
		
		List<MarketDataDTO> marketDataDTOs = new ArrayList<MarketDataDTO>();
		
		for (MarketData marketData : marketDatas) {
			marketDataDTOs.add(convertMarketDataToMarketDataDTO(marketData,convertCriteria));
		}
		
		return marketDataDTOs;

	}
	
	public MarketDataDTO convertMarketDataToMarketDataDTO(MarketData marketData, MarketDataConvertCriteriaDTO convertCriteria) {
		
		MarketDataDTO marketDataDTO = new MarketDataDTO();
		
		marketDataDTO.setMarketDataId(marketData.getMarketDataId());

	
		marketDataDTO.setSymbol(marketData.getSymbol());

	
		marketDataDTO.setName(marketData.getName());

	
		marketDataDTO.setPrice(marketData.getPrice());

	
		marketDataDTO.setCurrency(marketData.getCurrency());

	

		
		return marketDataDTO;
	}

	public ResultDTO updateMarketData(MarketDataDTO marketDataDTO, RequestDTO requestDTO) {
		
		MarketData marketData = marketDataDao.getById(marketDataDTO.getMarketDataId());

		marketData.setMarketDataId(ControllerUtils.setValue(marketData.getMarketDataId(), marketDataDTO.getMarketDataId()));

		marketData.setSymbol(ControllerUtils.setValue(marketData.getSymbol(), marketDataDTO.getSymbol()));

		marketData.setName(ControllerUtils.setValue(marketData.getName(), marketDataDTO.getName()));

		marketData.setPrice(ControllerUtils.setValue(marketData.getPrice(), marketDataDTO.getPrice()));

		marketData.setCurrency(ControllerUtils.setValue(marketData.getCurrency(), marketDataDTO.getCurrency()));



        marketData = marketDataDao.save(marketData);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public MarketDataDTO getMarketDataDTOById(Integer marketDataId) {
	
		MarketData marketData = marketDataDao.getById(marketDataId);
			
		
		MarketDataConvertCriteriaDTO convertCriteria = new MarketDataConvertCriteriaDTO();
		return(this.convertMarketDataToMarketDataDTO(marketData,convertCriteria));
	}







}
