package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.Trade;





public interface TradeDAO extends GenericDAO<Trade, Integer> {
  
	List<Trade> findAll();
	






}


