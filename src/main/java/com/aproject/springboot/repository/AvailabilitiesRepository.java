package com.aproject.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.aproject.springboot.dto.AvailabilitiesDto;
import com.aproject.springboot.entity.Availabilities;

import jakarta.transaction.Transactional;

@Repository
public interface AvailabilitiesRepository extends JpaRepository<Availabilities,Long> {
	
	@Modifying
    @Transactional
    @Query(value = "INSERT INTO availabilities (a_id, host_id, start_date, end_date, start_time, end_time) " +
            "VALUES (:#{#dto.aId}, :#{#dto.uId}, :#{#dto.startDate}, :#{#dto.endDate}, :#{#dto.startTime}, :#{#dto.endTime})",
            nativeQuery = true)
    void insertAvailabilities(@Param("dto") AvailabilitiesDto dto);
	
	@Query("SELECT new com.aproject.springboot.dto.AvailabilitiesDto(a.aId, a.uId.uId, a.startDate, a.endDate, a.startTime, a.endTime) FROM Availabilities a")
	List<AvailabilitiesDto> findAllAvailabilityDtos();


}
