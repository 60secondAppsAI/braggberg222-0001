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
import com.braggberg222.dao.EconomyIndicatorDAO;
import com.braggberg222.domain.EconomyIndicator;
import com.braggberg222.dto.EconomyIndicatorDTO;
import com.braggberg222.dto.EconomyIndicatorSearchDTO;
import com.braggberg222.dto.EconomyIndicatorPageDTO;
import com.braggberg222.dto.EconomyIndicatorConvertCriteriaDTO;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import com.braggberg222.service.EconomyIndicatorService;
import com.braggberg222.util.ControllerUtils;





@Service
public class EconomyIndicatorServiceImpl extends GenericServiceImpl<EconomyIndicator, Integer> implements EconomyIndicatorService {

    private final static Logger logger = LoggerFactory.getLogger(EconomyIndicatorServiceImpl.class);

	@Autowired
	EconomyIndicatorDAO economyIndicatorDao;

	


	@Override
	public GenericDAO<EconomyIndicator, Integer> getDAO() {
		return (GenericDAO<EconomyIndicator, Integer>) economyIndicatorDao;
	}
	
	public List<EconomyIndicator> findAll () {
		List<EconomyIndicator> economyIndicators = economyIndicatorDao.findAll();
		
		return economyIndicators;	
		
	}

	public ResultDTO addEconomyIndicator(EconomyIndicatorDTO economyIndicatorDTO, RequestDTO requestDTO) {

		EconomyIndicator economyIndicator = new EconomyIndicator();

		economyIndicator.setEconomyIndicatorId(economyIndicatorDTO.getEconomyIndicatorId());


		economyIndicator.setName(economyIndicatorDTO.getName());


		economyIndicator.setValue(economyIndicatorDTO.getValue());


		economyIndicator.setReportingDate(economyIndicatorDTO.getReportingDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		economyIndicator = economyIndicatorDao.save(economyIndicator);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<EconomyIndicator> getAllEconomyIndicators(Pageable pageable) {
		return economyIndicatorDao.findAll(pageable);
	}

	public Page<EconomyIndicator> getAllEconomyIndicators(Specification<EconomyIndicator> spec, Pageable pageable) {
		return economyIndicatorDao.findAll(spec, pageable);
	}

	public ResponseEntity<EconomyIndicatorPageDTO> getEconomyIndicators(EconomyIndicatorSearchDTO economyIndicatorSearchDTO) {
	
			Integer economyIndicatorId = economyIndicatorSearchDTO.getEconomyIndicatorId(); 
 			String name = economyIndicatorSearchDTO.getName(); 
    			String sortBy = economyIndicatorSearchDTO.getSortBy();
			String sortOrder = economyIndicatorSearchDTO.getSortOrder();
			String searchQuery = economyIndicatorSearchDTO.getSearchQuery();
			Integer page = economyIndicatorSearchDTO.getPage();
			Integer size = economyIndicatorSearchDTO.getSize();

	        Specification<EconomyIndicator> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, economyIndicatorId, "economyIndicatorId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<EconomyIndicator> economyIndicators = this.getAllEconomyIndicators(spec, pageable);
		
		//System.out.println(String.valueOf(economyIndicators.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(economyIndicators.getTotalPages()));
		
		List<EconomyIndicator> economyIndicatorsList = economyIndicators.getContent();
		
		EconomyIndicatorConvertCriteriaDTO convertCriteria = new EconomyIndicatorConvertCriteriaDTO();
		List<EconomyIndicatorDTO> economyIndicatorDTOs = this.convertEconomyIndicatorsToEconomyIndicatorDTOs(economyIndicatorsList,convertCriteria);
		
		EconomyIndicatorPageDTO economyIndicatorPageDTO = new EconomyIndicatorPageDTO();
		economyIndicatorPageDTO.setEconomyIndicators(economyIndicatorDTOs);
		economyIndicatorPageDTO.setTotalElements(economyIndicators.getTotalElements());
		return ResponseEntity.ok(economyIndicatorPageDTO);
	}

	public List<EconomyIndicatorDTO> convertEconomyIndicatorsToEconomyIndicatorDTOs(List<EconomyIndicator> economyIndicators, EconomyIndicatorConvertCriteriaDTO convertCriteria) {
		
		List<EconomyIndicatorDTO> economyIndicatorDTOs = new ArrayList<EconomyIndicatorDTO>();
		
		for (EconomyIndicator economyIndicator : economyIndicators) {
			economyIndicatorDTOs.add(convertEconomyIndicatorToEconomyIndicatorDTO(economyIndicator,convertCriteria));
		}
		
		return economyIndicatorDTOs;

	}
	
	public EconomyIndicatorDTO convertEconomyIndicatorToEconomyIndicatorDTO(EconomyIndicator economyIndicator, EconomyIndicatorConvertCriteriaDTO convertCriteria) {
		
		EconomyIndicatorDTO economyIndicatorDTO = new EconomyIndicatorDTO();
		
		economyIndicatorDTO.setEconomyIndicatorId(economyIndicator.getEconomyIndicatorId());

	
		economyIndicatorDTO.setName(economyIndicator.getName());

	
		economyIndicatorDTO.setValue(economyIndicator.getValue());

	
		economyIndicatorDTO.setReportingDate(economyIndicator.getReportingDate());

	

		
		return economyIndicatorDTO;
	}

	public ResultDTO updateEconomyIndicator(EconomyIndicatorDTO economyIndicatorDTO, RequestDTO requestDTO) {
		
		EconomyIndicator economyIndicator = economyIndicatorDao.getById(economyIndicatorDTO.getEconomyIndicatorId());

		economyIndicator.setEconomyIndicatorId(ControllerUtils.setValue(economyIndicator.getEconomyIndicatorId(), economyIndicatorDTO.getEconomyIndicatorId()));

		economyIndicator.setName(ControllerUtils.setValue(economyIndicator.getName(), economyIndicatorDTO.getName()));

		economyIndicator.setValue(ControllerUtils.setValue(economyIndicator.getValue(), economyIndicatorDTO.getValue()));

		economyIndicator.setReportingDate(ControllerUtils.setValue(economyIndicator.getReportingDate(), economyIndicatorDTO.getReportingDate()));



        economyIndicator = economyIndicatorDao.save(economyIndicator);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public EconomyIndicatorDTO getEconomyIndicatorDTOById(Integer economyIndicatorId) {
	
		EconomyIndicator economyIndicator = economyIndicatorDao.getById(economyIndicatorId);
			
		
		EconomyIndicatorConvertCriteriaDTO convertCriteria = new EconomyIndicatorConvertCriteriaDTO();
		return(this.convertEconomyIndicatorToEconomyIndicatorDTO(economyIndicator,convertCriteria));
	}







}
