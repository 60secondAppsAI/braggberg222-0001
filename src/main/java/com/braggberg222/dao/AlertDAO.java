package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.Alert;





public interface AlertDAO extends GenericDAO<Alert, Integer> {
  
	List<Alert> findAll();
	






}


