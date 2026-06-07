package com.aproject.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aproject.springboot.dto.SlotBookingDto;
import com.aproject.springboot.dto.SlotsDto;
import com.aproject.springboot.entity.Users;
import com.aproject.springboot.repository.SlotsRepository;

@Service
public class SlotsService implements SlotsServiceDeclarations{

	@Autowired
	private SlotsRepository slotsDao;
	
	public List<SlotsDto> getSlotsByHostId(Users hostId){
		return slotsDao.findByHostId(hostId);
	}
	
	public void bookSlots(SlotBookingDto slot)
	{
		slotsDao.bookSlot(slot);
	}
	
	public void saveSlot(SlotsDto dto) {
        slotsDao.saveSlot(dto);
    }
	
}
