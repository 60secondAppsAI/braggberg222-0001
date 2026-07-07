package com.braggberg222.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AnalystReportPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<AnalystReportDTO> analystReports;
}





