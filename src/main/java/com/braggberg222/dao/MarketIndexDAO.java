package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.MarketIndex;





public interface MarketIndexDAO extends GenericDAO<MarketIndex, Integer> {
  
	List<MarketIndex> findAll();
	






}


