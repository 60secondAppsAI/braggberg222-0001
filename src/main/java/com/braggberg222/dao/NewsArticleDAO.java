package com.braggberg222.dao;

import java.util.List;

import com.braggberg222.dao.GenericDAO;
import com.braggberg222.domain.NewsArticle;





public interface NewsArticleDAO extends GenericDAO<NewsArticle, Integer> {
  
	List<NewsArticle> findAll();
	






}


