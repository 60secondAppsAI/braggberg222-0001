package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.Contact;





public interface ContactDAO extends GenericDAO<Contact, Integer> {
  
	List<Contact> findAll();
	






}


