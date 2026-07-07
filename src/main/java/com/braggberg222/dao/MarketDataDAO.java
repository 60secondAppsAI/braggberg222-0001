package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.MarketData;





public interface MarketDataDAO extends GenericDAO<MarketData, Integer> {
  
	List<MarketData> findAll();
	






}


