package com.aproject.springboot.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aproject.springboot.dto.AvailabilitiesDto;
import com.aproject.springboot.dto.SlotsDto;
import com.aproject.springboot.entity.Status;
import com.aproject.springboot.repository.AvailabilitiesRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class AvailabilitiesService implements AvailabilitiesServiceDeclarations {
	@Autowired
	private AvailabilitiesRepository availabilitiesDao;

	@Autowired
	private SlotsService slotsService;
	
	@PersistenceContext
    private EntityManager entityManager;

	public void insertCalender(AvailabilitiesDto a) {

		availabilitiesDao.insertAvailabilities(a);
		Long aId = (Long) entityManager.createNativeQuery("SELECT LAST_INSERT_ID()").getSingleResult();
		 a.setaId(aId);
		generateSlots(a);
	}

	public List<AvailabilitiesDto> getAllCalenders() {
		return availabilitiesDao.findAllAvailabilityDtos();
	}

	public void generateSlots(AvailabilitiesDto availDto) {
		LocalDate currentDate = availDto.getStartDate();
		LocalTime currentTime = availDto.getStartTime();
		LocalTime endTime = availDto.getEndTime();
		while (!currentDate.isAfter(availDto.getEndDate())
				|| (currentDate.isEqual(availDto.getEndDate()) && !currentTime.isAfter(endTime))) {
			SlotsDto slotDto = new SlotsDto();
			slotDto.setDate(currentDate);
			slotDto.setStartTime(currentTime);
			slotDto.setEndTime(currentTime.plusHours(1));
			slotDto.setStatus(Status.AVAILABLE);
			slotDto.setHostId(availDto.getuId());
			slotDto.setaId(availDto.getaId());
			slotDto.setAttendingUserId(null);

			slotsService.saveSlot(slotDto);

			currentTime = currentTime.plusHours(1);
			if (currentTime.isAfter(endTime)) {
				currentTime = availDto.getStartTime();
				currentDate = currentDate.plusDays(1);
			}
		}
	}



}
