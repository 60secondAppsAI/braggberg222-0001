package com.braggberg222.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggberg222.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggberg222.domain.NewsArticle;
import com.braggberg222.dto.NewsArticleDTO;
import com.braggberg222.dto.NewsArticleSearchDTO;
import com.braggberg222.dto.NewsArticlePageDTO;
import com.braggberg222.service.NewsArticleService;
import com.braggberg222.dto.common.RequestDTO;
import com.braggberg222.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/newsArticle")
@RestController
public class NewsArticleController {

	private final static Logger logger = LoggerFactory.getLogger(NewsArticleController.class);

	@Autowired
	NewsArticleService newsArticleService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<NewsArticle> getAll() {

		List<NewsArticle> newsArticles = newsArticleService.findAll();
		
		return newsArticles;	
	}

	@GetMapping(value = "/{newsArticleId}")
	@ResponseBody
	public NewsArticleDTO getNewsArticle(@PathVariable Integer newsArticleId) {
		
		return (newsArticleService.getNewsArticleDTOById(newsArticleId));
	}

 	@RequestMapping(value = "/addNewsArticle", method = RequestMethod.POST)
	public ResponseEntity<?> addNewsArticle(@RequestBody NewsArticleDTO newsArticleDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = newsArticleService.addNewsArticle(newsArticleDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/newsArticles")
	public ResponseEntity<NewsArticlePageDTO> getNewsArticles(NewsArticleSearchDTO newsArticleSearchDTO) {
 
		return newsArticleService.getNewsArticles(newsArticleSearchDTO);
	}	

	@RequestMapping(value = "/updateNewsArticle", method = RequestMethod.POST)
	public ResponseEntity<?> updateNewsArticle(@RequestBody NewsArticleDTO newsArticleDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = newsArticleService.updateNewsArticle(newsArticleDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
