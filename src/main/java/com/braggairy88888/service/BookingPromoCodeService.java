package com.braggairy88888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy88888.domain.BookingPromoCode;
import com.braggairy88888.dto.BookingPromoCodeDTO;
import com.braggairy88888.dto.BookingPromoCodeSearchDTO;
import com.braggairy88888.dto.BookingPromoCodePageDTO;
import com.braggairy88888.dto.BookingPromoCodeConvertCriteriaDTO;
import com.braggairy88888.service.GenericService;
import com.braggairy88888.dto.common.RequestDTO;
import com.braggairy88888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BookingPromoCodeService extends GenericService<BookingPromoCode, Integer> {

	List<BookingPromoCode> findAll();

	ResultDTO addBookingPromoCode(BookingPromoCodeDTO bookingPromoCodeDTO, RequestDTO requestDTO);

	ResultDTO updateBookingPromoCode(BookingPromoCodeDTO bookingPromoCodeDTO, RequestDTO requestDTO);

    Page<BookingPromoCode> getAllBookingPromoCodes(Pageable pageable);

    Page<BookingPromoCode> getAllBookingPromoCodes(Specification<BookingPromoCode> spec, Pageable pageable);

	ResponseEntity<BookingPromoCodePageDTO> getBookingPromoCodes(BookingPromoCodeSearchDTO bookingPromoCodeSearchDTO);
	
	List<BookingPromoCodeDTO> convertBookingPromoCodesToBookingPromoCodeDTOs(List<BookingPromoCode> bookingPromoCodes, BookingPromoCodeConvertCriteriaDTO convertCriteria);

	BookingPromoCodeDTO getBookingPromoCodeDTOById(Integer bookingPromoCodeId);







}





