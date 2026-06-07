package com.aproject.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.aproject.springboot.dto.SlotBookingDto;
import com.aproject.springboot.dto.SlotsDto;
import com.aproject.springboot.entity.Slots;
import com.aproject.springboot.entity.Users;

import jakarta.transaction.Transactional;

@Repository
public interface SlotsRepository extends JpaRepository<Slots,Long>{

	@Query("SELECT new com.aproject.springboot.dto.SlotsDto(s.slotId,s.aId.aId,s.hostId.uId,s.startTime,s.endTime,s.date,s.status,s.attendingUserId.uId) FROM Slots s")
	public List<SlotsDto> findByHostId(Users hostId);
	
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO slots (slot_id, availability_id, host_id, start_time, end_time, date, status, attending_user_id) " +
	        "VALUES (:#{#dto.slotId},:#{#dto.aId}, :#{#dto.hostId}, :#{#dto.startTime}, :#{#dto.endTime}, :#{#dto.date}, 'AVAILABLE', :#{#dto.attendingUserId})",
	        nativeQuery = true)
	void saveSlot(@Param("dto") SlotsDto dto);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE slots SET status = 'BOOKED', attending_user_id = :#{#dto.attendingUserId} WHERE slot_id = :#{#dto.slotId}", nativeQuery = true)
	void bookSlot(@Param("dto") SlotBookingDto dto);

	

}
