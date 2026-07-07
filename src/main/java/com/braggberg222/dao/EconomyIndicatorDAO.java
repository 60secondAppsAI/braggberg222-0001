package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.EconomyIndicator;





public interface EconomyIndicatorDAO extends GenericDAO<EconomyIndicator, Integer> {
  
	List<EconomyIndicator> findAll();
	






}


