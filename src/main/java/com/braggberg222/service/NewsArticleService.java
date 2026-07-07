package com.braggberg222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggberg222.domain.NewsArticle;
import com.braggberg222.dto.NewsArticleDTO;
import com.braggberg222.dto.NewsArticleSearchDTO;
import com.braggberg222.dto.NewsArticlePageDTO;
import com.braggberg222.dto.NewsArticleConvertCriteriaDTO;
import com.braggberg222.service.GenericService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface NewsArticleService extends GenericService<NewsArticle, Integer> {

	List<NewsArticle> findAll();

	ResultDTO addNewsArticle(NewsArticleDTO newsArticleDTO, RequestDTO requestDTO);

	ResultDTO updateNewsArticle(NewsArticleDTO newsArticleDTO, RequestDTO requestDTO);

    Page<NewsArticle> getAllNewsArticles(Pageable pageable);

    Page<NewsArticle> getAllNewsArticles(Specification<NewsArticle> spec, Pageable pageable);

	ResponseEntity<NewsArticlePageDTO> getNewsArticles(NewsArticleSearchDTO newsArticleSearchDTO);
	
	List<NewsArticleDTO> convertNewsArticlesToNewsArticleDTOs(List<NewsArticle> newsArticles, NewsArticleConvertCriteriaDTO convertCriteria);

	NewsArticleDTO getNewsArticleDTOById(Integer newsArticleId);







}





