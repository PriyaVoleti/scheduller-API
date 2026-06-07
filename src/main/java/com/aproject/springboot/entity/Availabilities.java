package com.aproject.springboot.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="availabilities")
public class Availabilities {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long aId;
	
	@OneToOne
	@JoinColumn(name="hostId",nullable=false)
	private Users uId;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(nullable=false)
	private LocalDate startDate;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(nullable=false)
	private LocalDate endDate;
	
	private LocalTime startTime;
	
	private LocalTime endTime;
	
	@JsonIgnore
	@OneToMany(mappedBy="aId",cascade=CascadeType.ALL)
	private List<Slots> slots;

	public Long getaId() {
		return aId;
	}

	public void setaId(Long aId) {
		this.aId = aId;
	}


	public Users getuId() {
		return uId;
	}

	public void setuId(Users uId) {
		this.uId = uId;
	}


	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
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

	public List<Slots> getSlots() {
		return slots;
	}

	public void setSlots(List<Slots> slots) {
		this.slots = slots;
	}

	@Override
	public String toString() {
		return "Availabilities [aId=" + aId + ", uId=" + uId + ", startDate=" + startDate + ", endDate=" + endDate
				+ ", startTime=" + startTime + ", endTime=" + endTime + ", slots=" + slots + "]";
	}

	

	

}
