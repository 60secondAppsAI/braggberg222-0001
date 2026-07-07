package com.braggberg222.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class EconomyIndicatorDTO {

	private Integer economyIndicatorId;

	private String name;

	private double value;

	private Date reportingDate;






}
