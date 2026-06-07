package com.aproject.springboot.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="slots")
public class Slots {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long slotId;
	
	@ManyToOne
	@JoinColumn(name="availabilityId")
	private Availabilities aId;
	
	@ManyToOne
	@JoinColumn(name="hostId",nullable=false)
	private Users hostId;

	private LocalTime startTime;
	
	private LocalTime endTime;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(nullable=false)
	private LocalDate date;
	
	@Enumerated(EnumType.STRING)
	@Column(name="status",length=10)
	private Status status;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="attendingUserId")
	private Users attendingUserId;

	public Users getHostId() {
		return hostId;
	}

	public void setHostId(Users hostId) {
		this.hostId = hostId;
	}
	
	public Long getSlotId() {
		return slotId;
	}

	public void setSlotId(Long slotId) {
		this.slotId = slotId;
	}

	public Availabilities getaId() {
		return aId;
	}

	public void setaId(Availabilities aId) {
		this.aId = aId;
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

	public Users getAttendingUserId() {
		return attendingUserId;
	}

	public void setAttendingUserId(Users attendingUserId) {
		this.attendingUserId = attendingUserId;
	}

	@Override
	public String toString() {
		return "Slots [slotId=" + slotId + ", aId=" + aId + ", hostId=" + hostId + ", startTime=" + startTime
				+ ", endTime=" + endTime + ", date=" + date + ", status=" + status + ", attendingUserId="
				+ attendingUserId + "]";
	}

	

	

	
}
