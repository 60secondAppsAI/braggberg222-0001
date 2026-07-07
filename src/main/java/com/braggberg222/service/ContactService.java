package com.braggberg222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggberg222.domain.Contact;
import com.braggberg222.dto.ContactDTO;
import com.braggberg222.dto.ContactSearchDTO;
import com.braggberg222.dto.ContactPageDTO;
import com.braggberg222.dto.ContactConvertCriteriaDTO;
import com.braggberg222.service.GenericService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ContactService extends GenericService<Contact, Integer> {

	List<Contact> findAll();

	ResultDTO addContact(ContactDTO contactDTO, RequestDTO requestDTO);

	ResultDTO updateContact(ContactDTO contactDTO, RequestDTO requestDTO);

    Page<Contact> getAllContacts(Pageable pageable);

    Page<Contact> getAllContacts(Specification<Contact> spec, Pageable pageable);

	ResponseEntity<ContactPageDTO> getContacts(ContactSearchDTO contactSearchDTO);
	
	List<ContactDTO> convertContactsToContactDTOs(List<Contact> contacts, ContactConvertCriteriaDTO convertCriteria);

	ContactDTO getContactDTOById(Integer contactId);







}





