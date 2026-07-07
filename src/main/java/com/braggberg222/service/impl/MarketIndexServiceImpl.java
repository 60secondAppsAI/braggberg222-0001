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
import com.braggberg222.dao.MarketIndexDAO;
import com.braggberg222.domain.MarketIndex;
import com.braggberg222.dto.MarketIndexDTO;
import com.braggberg222.dto.MarketIndexSearchDTO;
import com.braggberg222.dto.MarketIndexPageDTO;
import com.braggberg222.dto.MarketIndexConvertCriteriaDTO;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import com.braggberg222.service.MarketIndexService;
import com.braggberg222.util.ControllerUtils;





@Service
public class MarketIndexServiceImpl extends GenericServiceImpl<MarketIndex, Integer> implements MarketIndexService {

    private final static Logger logger = LoggerFactory.getLogger(MarketIndexServiceImpl.class);

	@Autowired
	MarketIndexDAO marketIndexDao;

	


	@Override
	public GenericDAO<MarketIndex, Integer> getDAO() {
		return (GenericDAO<MarketIndex, Integer>) marketIndexDao;
	}
	
	public List<MarketIndex> findAll () {
		List<MarketIndex> marketIndexs = marketIndexDao.findAll();
		
		return marketIndexs;	
		
	}

	public ResultDTO addMarketIndex(MarketIndexDTO marketIndexDTO, RequestDTO requestDTO) {

		MarketIndex marketIndex = new MarketIndex();

		marketIndex.setMarketIndexId(marketIndexDTO.getMarketIndexId());


		marketIndex.setName(marketIndexDTO.getName());


		marketIndex.setSymbol(marketIndexDTO.getSymbol());


		marketIndex.setLastUpdated(marketIndexDTO.getLastUpdated());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		marketIndex = marketIndexDao.save(marketIndex);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<MarketIndex> getAllMarketIndexs(Pageable pageable) {
		return marketIndexDao.findAll(pageable);
	}

	public Page<MarketIndex> getAllMarketIndexs(Specification<MarketIndex> spec, Pageable pageable) {
		return marketIndexDao.findAll(spec, pageable);
	}

	public ResponseEntity<MarketIndexPageDTO> getMarketIndexs(MarketIndexSearchDTO marketIndexSearchDTO) {
	
			Integer marketIndexId = marketIndexSearchDTO.getMarketIndexId(); 
 			String name = marketIndexSearchDTO.getName(); 
 			String symbol = marketIndexSearchDTO.getSymbol(); 
   			String sortBy = marketIndexSearchDTO.getSortBy();
			String sortOrder = marketIndexSearchDTO.getSortOrder();
			String searchQuery = marketIndexSearchDTO.getSearchQuery();
			Integer page = marketIndexSearchDTO.getPage();
			Integer size = marketIndexSearchDTO.getSize();

	        Specification<MarketIndex> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, marketIndexId, "marketIndexId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, symbol, "symbol"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("symbol")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<MarketIndex> marketIndexs = this.getAllMarketIndexs(spec, pageable);
		
		//System.out.println(String.valueOf(marketIndexs.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(marketIndexs.getTotalPages()));
		
		List<MarketIndex> marketIndexsList = marketIndexs.getContent();
		
		MarketIndexConvertCriteriaDTO convertCriteria = new MarketIndexConvertCriteriaDTO();
		List<MarketIndexDTO> marketIndexDTOs = this.convertMarketIndexsToMarketIndexDTOs(marketIndexsList,convertCriteria);
		
		MarketIndexPageDTO marketIndexPageDTO = new MarketIndexPageDTO();
		marketIndexPageDTO.setMarketIndexs(marketIndexDTOs);
		marketIndexPageDTO.setTotalElements(marketIndexs.getTotalElements());
		return ResponseEntity.ok(marketIndexPageDTO);
	}

	public List<MarketIndexDTO> convertMarketIndexsToMarketIndexDTOs(List<MarketIndex> marketIndexs, MarketIndexConvertCriteriaDTO convertCriteria) {
		
		List<MarketIndexDTO> marketIndexDTOs = new ArrayList<MarketIndexDTO>();
		
		for (MarketIndex marketIndex : marketIndexs) {
			marketIndexDTOs.add(convertMarketIndexToMarketIndexDTO(marketIndex,convertCriteria));
		}
		
		return marketIndexDTOs;

	}
	
	public MarketIndexDTO convertMarketIndexToMarketIndexDTO(MarketIndex marketIndex, MarketIndexConvertCriteriaDTO convertCriteria) {
		
		MarketIndexDTO marketIndexDTO = new MarketIndexDTO();
		
		marketIndexDTO.setMarketIndexId(marketIndex.getMarketIndexId());

	
		marketIndexDTO.setName(marketIndex.getName());

	
		marketIndexDTO.setSymbol(marketIndex.getSymbol());

	
		marketIndexDTO.setLastUpdated(marketIndex.getLastUpdated());

	

		
		return marketIndexDTO;
	}

	public ResultDTO updateMarketIndex(MarketIndexDTO marketIndexDTO, RequestDTO requestDTO) {
		
		MarketIndex marketIndex = marketIndexDao.getById(marketIndexDTO.getMarketIndexId());

		marketIndex.setMarketIndexId(ControllerUtils.setValue(marketIndex.getMarketIndexId(), marketIndexDTO.getMarketIndexId()));

		marketIndex.setName(ControllerUtils.setValue(marketIndex.getName(), marketIndexDTO.getName()));

		marketIndex.setSymbol(ControllerUtils.setValue(marketIndex.getSymbol(), marketIndexDTO.getSymbol()));

		marketIndex.setLastUpdated(ControllerUtils.setValue(marketIndex.getLastUpdated(), marketIndexDTO.getLastUpdated()));



        marketIndex = marketIndexDao.save(marketIndex);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public MarketIndexDTO getMarketIndexDTOById(Integer marketIndexId) {
	
		MarketIndex marketIndex = marketIndexDao.getById(marketIndexId);
			
		
		MarketIndexConvertCriteriaDTO convertCriteria = new MarketIndexConvertCriteriaDTO();
		return(this.convertMarketIndexToMarketIndexDTO(marketIndex,convertCriteria));
	}







}
