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
import com.braggberg222.dao.SecurityDAO;
import com.braggberg222.domain.Security;
import com.braggberg222.dto.SecurityDTO;
import com.braggberg222.dto.SecuritySearchDTO;
import com.braggberg222.dto.SecurityPageDTO;
import com.braggberg222.dto.SecurityConvertCriteriaDTO;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import com.braggberg222.service.SecurityService;
import com.braggberg222.util.ControllerUtils;





@Service
public class SecurityServiceImpl extends GenericServiceImpl<Security, Integer> implements SecurityService {

    private final static Logger logger = LoggerFactory.getLogger(SecurityServiceImpl.class);

	@Autowired
	SecurityDAO securityDao;

	


	@Override
	public GenericDAO<Security, Integer> getDAO() {
		return (GenericDAO<Security, Integer>) securityDao;
	}
	
	public List<Security> findAll () {
		List<Security> securitys = securityDao.findAll();
		
		return securitys;	
		
	}

	public ResultDTO addSecurity(SecurityDTO securityDTO, RequestDTO requestDTO) {

		Security security = new Security();

		security.setSecurityId(securityDTO.getSecurityId());


		security.setSymbol(securityDTO.getSymbol());


		security.setName(securityDTO.getName());


		security.setSecurityType(securityDTO.getSecurityType());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		security = securityDao.save(security);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Security> getAllSecuritys(Pageable pageable) {
		return securityDao.findAll(pageable);
	}

	public Page<Security> getAllSecuritys(Specification<Security> spec, Pageable pageable) {
		return securityDao.findAll(spec, pageable);
	}

	public ResponseEntity<SecurityPageDTO> getSecuritys(SecuritySearchDTO securitySearchDTO) {
	
			Integer securityId = securitySearchDTO.getSecurityId(); 
 			String symbol = securitySearchDTO.getSymbol(); 
 			String name = securitySearchDTO.getName(); 
 			String securityType = securitySearchDTO.getSecurityType(); 
 			String sortBy = securitySearchDTO.getSortBy();
			String sortOrder = securitySearchDTO.getSortOrder();
			String searchQuery = securitySearchDTO.getSearchQuery();
			Integer page = securitySearchDTO.getPage();
			Integer size = securitySearchDTO.getSize();

	        Specification<Security> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, securityId, "securityId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, symbol, "symbol"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, securityType, "securityType"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("symbol")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("securityType")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Security> securitys = this.getAllSecuritys(spec, pageable);
		
		//System.out.println(String.valueOf(securitys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(securitys.getTotalPages()));
		
		List<Security> securitysList = securitys.getContent();
		
		SecurityConvertCriteriaDTO convertCriteria = new SecurityConvertCriteriaDTO();
		List<SecurityDTO> securityDTOs = this.convertSecuritysToSecurityDTOs(securitysList,convertCriteria);
		
		SecurityPageDTO securityPageDTO = new SecurityPageDTO();
		securityPageDTO.setSecuritys(securityDTOs);
		securityPageDTO.setTotalElements(securitys.getTotalElements());
		return ResponseEntity.ok(securityPageDTO);
	}

	public List<SecurityDTO> convertSecuritysToSecurityDTOs(List<Security> securitys, SecurityConvertCriteriaDTO convertCriteria) {
		
		List<SecurityDTO> securityDTOs = new ArrayList<SecurityDTO>();
		
		for (Security security : securitys) {
			securityDTOs.add(convertSecurityToSecurityDTO(security,convertCriteria));
		}
		
		return securityDTOs;

	}
	
	public SecurityDTO convertSecurityToSecurityDTO(Security security, SecurityConvertCriteriaDTO convertCriteria) {
		
		SecurityDTO securityDTO = new SecurityDTO();
		
		securityDTO.setSecurityId(security.getSecurityId());

	
		securityDTO.setSymbol(security.getSymbol());

	
		securityDTO.setName(security.getName());

	
		securityDTO.setSecurityType(security.getSecurityType());

	

		
		return securityDTO;
	}

	public ResultDTO updateSecurity(SecurityDTO securityDTO, RequestDTO requestDTO) {
		
		Security security = securityDao.getById(securityDTO.getSecurityId());

		security.setSecurityId(ControllerUtils.setValue(security.getSecurityId(), securityDTO.getSecurityId()));

		security.setSymbol(ControllerUtils.setValue(security.getSymbol(), securityDTO.getSymbol()));

		security.setName(ControllerUtils.setValue(security.getName(), securityDTO.getName()));

		security.setSecurityType(ControllerUtils.setValue(security.getSecurityType(), securityDTO.getSecurityType()));



        security = securityDao.save(security);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public SecurityDTO getSecurityDTOById(Integer securityId) {
	
		Security security = securityDao.getById(securityId);
			
		
		SecurityConvertCriteriaDTO convertCriteria = new SecurityConvertCriteriaDTO();
		return(this.convertSecurityToSecurityDTO(security,convertCriteria));
	}







}
