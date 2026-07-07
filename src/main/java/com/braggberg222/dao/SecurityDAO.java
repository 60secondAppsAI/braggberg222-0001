package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.Security;





public interface SecurityDAO extends GenericDAO<Security, Integer> {
  
	List<Security> findAll();
	






}


