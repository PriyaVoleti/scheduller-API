package com.aproject.springboot.service;

import java.util.List;

import com.aproject.springboot.dto.SlotBookingDto;
import com.aproject.springboot.dto.SlotsDto;
import com.aproject.springboot.entity.Users;

public interface SlotsServiceDeclarations {
	public List<SlotsDto> getSlotsByHostId(Users hostId);
	public void bookSlots(SlotBookingDto slot);

}
