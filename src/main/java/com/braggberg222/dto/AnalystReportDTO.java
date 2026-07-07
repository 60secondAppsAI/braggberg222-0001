package com.braggberg222.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class AnalystReportDTO {

	private Integer analystReportId;

	private String title;

	private String content;

	private Date publicationDate;






}
