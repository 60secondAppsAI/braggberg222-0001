package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.AnalystReport;





public interface AnalystReportDAO extends GenericDAO<AnalystReport, Integer> {
  
	List<AnalystReport> findAll();
	






}


