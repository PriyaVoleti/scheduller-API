package com.aproject.springboot.dto;

public class SlotBookingDto {
	
	private Long slotId;
	private Long attendingUserId;
	
	
	public SlotBookingDto() {
		super();
	}

	public SlotBookingDto(Long slotId, Long attendingUserId) {
		super();
		this.slotId = slotId;
		this.attendingUserId = attendingUserId;
	}
	
	public Long getSlotId() {
		return slotId;
	}
	public void setSlotId(Long slotId) {
		this.slotId = slotId;
	}
	public Long getAttendingUserId() {
		return attendingUserId;
	}
	public void setAttendingUserId(Long attendingUserId) {
		this.attendingUserId = attendingUserId;
	}
	
	

}
