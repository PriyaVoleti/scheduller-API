package com.aproject.springboot.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.aproject.springboot.entity.Status;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class SlotsDto {

	private Long slotId;
	private Long aId;
	private Long hostId;
	private LocalTime startTime;
	private LocalTime endTime;
	private LocalDate date;
	
	@Enumerated(EnumType.STRING)
	private Status status;
	private Long attendingUserId;

	
	public SlotsDto() {
		super();
	}

	public SlotsDto(Long slotId, Long aId, Long hostId, LocalTime startTime, LocalTime endTime, LocalDate date,
			Status status, Long attendingUserId) {
		super();
		this.slotId = slotId;
		this.aId = aId;
		this.hostId = hostId;
		this.startTime = startTime;
		this.endTime = endTime;
		this.date = date;
		this.status = status;
		this.attendingUserId = attendingUserId;
	}

	public Long getSlotId() {
		return slotId;
	}

	public void setSlotId(Long slotId) {
		this.slotId = slotId;
	}

	public Long getHostId() {
		return hostId;
	}

	public void setHostId(Long hostId) {
		this.hostId = hostId;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public Long getAttendingUserId() {
		return attendingUserId;
	}

	public void setAttendingUserId(Long attendingUserId) {
		this.attendingUserId = attendingUserId;
	}

	public Long getaId() {
		return aId;
	}

	public void setaId(Long aId) {
		this.aId = aId;
	}

	@Override
	public String toString() {
		return "SlotsDto [slotId=" + slotId + ", aId=" + aId + ", hostId=" + hostId + ", startTime=" + startTime
				+ ", endTime=" + endTime + ", date=" + date + ", status=" + status + ", attendingUserId="
				+ attendingUserId + "]";
	}

	

	

}
