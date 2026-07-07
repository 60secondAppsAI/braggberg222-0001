package com.braggberg222.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class MarketIndexDTO {

	private Integer marketIndexId;

	private String name;

	private String symbol;

	private Date lastUpdated;






}
