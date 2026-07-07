package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.Currency;





public interface CurrencyDAO extends GenericDAO<Currency, Integer> {
  
	List<Currency> findAll();
	






}


