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
import com.braggberg222.dao.AnalystReportDAO;
import com.braggberg222.domain.AnalystReport;
import com.braggberg222.dto.AnalystReportDTO;
import com.braggberg222.dto.AnalystReportSearchDTO;
import com.braggberg222.dto.AnalystReportPageDTO;
import com.braggberg222.dto.AnalystReportConvertCriteriaDTO;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import com.braggberg222.service.AnalystReportService;
import com.braggberg222.util.ControllerUtils;





@Service
public class AnalystReportServiceImpl extends GenericServiceImpl<AnalystReport, Integer> implements AnalystReportService {

    private final static Logger logger = LoggerFactory.getLogger(AnalystReportServiceImpl.class);

	@Autowired
	AnalystReportDAO analystReportDao;

	


	@Override
	public GenericDAO<AnalystReport, Integer> getDAO() {
		return (GenericDAO<AnalystReport, Integer>) analystReportDao;
	}
	
	public List<AnalystReport> findAll () {
		List<AnalystReport> analystReports = analystReportDao.findAll();
		
		return analystReports;	
		
	}

	public ResultDTO addAnalystReport(AnalystReportDTO analystReportDTO, RequestDTO requestDTO) {

		AnalystReport analystReport = new AnalystReport();

		analystReport.setAnalystReportId(analystReportDTO.getAnalystReportId());


		analystReport.setTitle(analystReportDTO.getTitle());


		analystReport.setContent(analystReportDTO.getContent());


		analystReport.setPublicationDate(analystReportDTO.getPublicationDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		analystReport = analystReportDao.save(analystReport);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AnalystReport> getAllAnalystReports(Pageable pageable) {
		return analystReportDao.findAll(pageable);
	}

	public Page<AnalystReport> getAllAnalystReports(Specification<AnalystReport> spec, Pageable pageable) {
		return analystReportDao.findAll(spec, pageable);
	}

	public ResponseEntity<AnalystReportPageDTO> getAnalystReports(AnalystReportSearchDTO analystReportSearchDTO) {
	
			Integer analystReportId = analystReportSearchDTO.getAnalystReportId(); 
 			String title = analystReportSearchDTO.getTitle(); 
 			String content = analystReportSearchDTO.getContent(); 
   			String sortBy = analystReportSearchDTO.getSortBy();
			String sortOrder = analystReportSearchDTO.getSortOrder();
			String searchQuery = analystReportSearchDTO.getSearchQuery();
			Integer page = analystReportSearchDTO.getPage();
			Integer size = analystReportSearchDTO.getSize();

	        Specification<AnalystReport> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, analystReportId, "analystReportId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
			spec = ControllerUtils.andIfNecessary(spec, content, "content"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("content")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<AnalystReport> analystReports = this.getAllAnalystReports(spec, pageable);
		
		//System.out.println(String.valueOf(analystReports.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(analystReports.getTotalPages()));
		
		List<AnalystReport> analystReportsList = analystReports.getContent();
		
		AnalystReportConvertCriteriaDTO convertCriteria = new AnalystReportConvertCriteriaDTO();
		List<AnalystReportDTO> analystReportDTOs = this.convertAnalystReportsToAnalystReportDTOs(analystReportsList,convertCriteria);
		
		AnalystReportPageDTO analystReportPageDTO = new AnalystReportPageDTO();
		analystReportPageDTO.setAnalystReports(analystReportDTOs);
		analystReportPageDTO.setTotalElements(analystReports.getTotalElements());
		return ResponseEntity.ok(analystReportPageDTO);
	}

	public List<AnalystReportDTO> convertAnalystReportsToAnalystReportDTOs(List<AnalystReport> analystReports, AnalystReportConvertCriteriaDTO convertCriteria) {
		
		List<AnalystReportDTO> analystReportDTOs = new ArrayList<AnalystReportDTO>();
		
		for (AnalystReport analystReport : analystReports) {
			analystReportDTOs.add(convertAnalystReportToAnalystReportDTO(analystReport,convertCriteria));
		}
		
		return analystReportDTOs;

	}
	
	public AnalystReportDTO convertAnalystReportToAnalystReportDTO(AnalystReport analystReport, AnalystReportConvertCriteriaDTO convertCriteria) {
		
		AnalystReportDTO analystReportDTO = new AnalystReportDTO();
		
		analystReportDTO.setAnalystReportId(analystReport.getAnalystReportId());

	
		analystReportDTO.setTitle(analystReport.getTitle());

	
		analystReportDTO.setContent(analystReport.getContent());

	
		analystReportDTO.setPublicationDate(analystReport.getPublicationDate());

	

		
		return analystReportDTO;
	}

	public ResultDTO updateAnalystReport(AnalystReportDTO analystReportDTO, RequestDTO requestDTO) {
		
		AnalystReport analystReport = analystReportDao.getById(analystReportDTO.getAnalystReportId());

		analystReport.setAnalystReportId(ControllerUtils.setValue(analystReport.getAnalystReportId(), analystReportDTO.getAnalystReportId()));

		analystReport.setTitle(ControllerUtils.setValue(analystReport.getTitle(), analystReportDTO.getTitle()));

		analystReport.setContent(ControllerUtils.setValue(analystReport.getContent(), analystReportDTO.getContent()));

		analystReport.setPublicationDate(ControllerUtils.setValue(analystReport.getPublicationDate(), analystReportDTO.getPublicationDate()));



        analystReport = analystReportDao.save(analystReport);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AnalystReportDTO getAnalystReportDTOById(Integer analystReportId) {
	
		AnalystReport analystReport = analystReportDao.getById(analystReportId);
			
		
		AnalystReportConvertCriteriaDTO convertCriteria = new AnalystReportConvertCriteriaDTO();
		return(this.convertAnalystReportToAnalystReportDTO(analystReport,convertCriteria));
	}







}
