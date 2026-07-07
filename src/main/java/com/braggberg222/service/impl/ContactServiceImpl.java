package com.braggberg222.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggberg222.dao.GenericDAO;
import com.braggberg222.service.GenericService;
import com.braggberg222.service.impl.GenericServiceImpl;
import com.braggberg222.dao.ContactDAO;
import com.braggberg222.domain.Contact;
import com.braggberg222.dto.ContactDTO;
import com.braggberg222.dto.ContactSearchDTO;
import com.braggberg222.dto.ContactPageDTO;
import com.braggberg222.dto.ContactConvertCriteriaDTO;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import com.braggberg222.service.ContactService;
import com.braggberg222.util.ControllerUtils;





@Service
public class ContactServiceImpl extends GenericServiceImpl<Contact, Integer> implements ContactService {

    private final static Logger logger = LoggerFactory.getLogger(ContactServiceImpl.class);

	@Autowired
	ContactDAO contactDao;

	


	@Override
	public GenericDAO<Contact, Integer> getDAO() {
		return (GenericDAO<Contact, Integer>) contactDao;
	}
	
	public List<Contact> findAll () {
		List<Contact> contacts = contactDao.findAll();
		
		return contacts;	
		
	}

	public ResultDTO addContact(ContactDTO contactDTO, RequestDTO requestDTO) {

		Contact contact = new Contact();

		contact.setContactId(contactDTO.getContactId());


		contact.setName(contactDTO.getName());


		contact.setRelationship(contactDTO.getRelationship());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		contact = contactDao.save(contact);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Contact> getAllContacts(Pageable pageable) {
		return contactDao.findAll(pageable);
	}

	public Page<Contact> getAllContacts(Specification<Contact> spec, Pageable pageable) {
		return contactDao.findAll(spec, pageable);
	}

	public ResponseEntity<ContactPageDTO> getContacts(ContactSearchDTO contactSearchDTO) {
	
			Integer contactId = contactSearchDTO.getContactId(); 
 			String name = contactSearchDTO.getName(); 
 			String relationship = contactSearchDTO.getRelationship(); 
 			String sortBy = contactSearchDTO.getSortBy();
			String sortOrder = contactSearchDTO.getSortOrder();
			String searchQuery = contactSearchDTO.getSearchQuery();
			Integer page = contactSearchDTO.getPage();
			Integer size = contactSearchDTO.getSize();

	        Specification<Contact> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, contactId, "contactId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, relationship, "relationship"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("relationship")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Contact> contacts = this.getAllContacts(spec, pageable);
		
		//System.out.println(String.valueOf(contacts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(contacts.getTotalPages()));
		
		List<Contact> contactsList = contacts.getContent();
		
		ContactConvertCriteriaDTO convertCriteria = new ContactConvertCriteriaDTO();
		List<ContactDTO> contactDTOs = this.convertContactsToContactDTOs(contactsList,convertCriteria);
		
		ContactPageDTO contactPageDTO = new ContactPageDTO();
		contactPageDTO.setContacts(contactDTOs);
		contactPageDTO.setTotalElements(contacts.getTotalElements());
		return ResponseEntity.ok(contactPageDTO);
	}

	public List<ContactDTO> convertContactsToContactDTOs(List<Contact> contacts, ContactConvertCriteriaDTO convertCriteria) {
		
		List<ContactDTO> contactDTOs = new ArrayList<ContactDTO>();
		
		for (Contact contact : contacts) {
			contactDTOs.add(convertContactToContactDTO(contact,convertCriteria));
		}
		
		return contactDTOs;

	}
	
	public ContactDTO convertContactToContactDTO(Contact contact, ContactConvertCriteriaDTO convertCriteria) {
		
		ContactDTO contactDTO = new ContactDTO();
		
		contactDTO.setContactId(contact.getContactId());

	
		contactDTO.setName(contact.getName());

	
		contactDTO.setRelationship(contact.getRelationship());

	

		
		return contactDTO;
	}

	public ResultDTO updateContact(ContactDTO contactDTO, RequestDTO requestDTO) {
		
		Contact contact = contactDao.getById(contactDTO.getContactId());

		contact.setContactId(ControllerUtils.setValue(contact.getContactId(), contactDTO.getContactId()));

		contact.setName(ControllerUtils.setValue(contact.getName(), contactDTO.getName()));

		contact.setRelationship(ControllerUtils.setValue(contact.getRelationship(), contactDTO.getRelationship()));



        contact = contactDao.save(contact);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ContactDTO getContactDTOById(Integer contactId) {
	
		Contact contact = contactDao.getById(contactId);
			
		
		ContactConvertCriteriaDTO convertCriteria = new ContactConvertCriteriaDTO();
		return(this.convertContactToContactDTO(contact,convertCriteria));
	}







}
