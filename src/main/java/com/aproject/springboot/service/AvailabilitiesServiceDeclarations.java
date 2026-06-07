package com.aproject.springboot.service;

import java.util.List;

import com.aproject.springboot.dto.AvailabilitiesDto;

public interface AvailabilitiesServiceDeclarations {

	public void insertCalender(AvailabilitiesDto a);
	public List<AvailabilitiesDto> getAllCalenders();
	public void generateSlots(AvailabilitiesDto availDto);
}
