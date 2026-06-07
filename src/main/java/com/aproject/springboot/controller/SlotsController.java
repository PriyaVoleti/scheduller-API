package com.aproject.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aproject.springboot.dto.SlotBookingDto;
import com.aproject.springboot.dto.SlotsDto;
import com.aproject.springboot.entity.Users;
import com.aproject.springboot.service.SlotsService;

@RestController
@RequestMapping("/slots")
public class SlotsController {
	
	@Autowired
	private SlotsService slotsService;
	
	@GetMapping("/getSlots/{id}")
	public List<SlotsDto> getSlotsByHostId(@PathVariable("id") Long hostId){
		System.out.println(hostId);
		Users u = new Users();
		u.setuId(hostId);
		return slotsService.getSlotsByHostId(u);
	}
	
	@PutMapping("/bookSlots")
	public void bookSlots(@RequestBody SlotBookingDto slot) {
		slotsService.bookSlots(slot);
	}

}
