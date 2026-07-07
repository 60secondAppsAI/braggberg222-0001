package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.Exchange;





public interface ExchangeDAO extends GenericDAO<Exchange, Integer> {
  
	List<Exchange> findAll();
	






}


