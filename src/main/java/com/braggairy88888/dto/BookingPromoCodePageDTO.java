package com.braggairy88888.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class BookingPromoCodePageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<BookingPromoCodeDTO> bookingPromoCodes;
}





