package com.braggairy88888.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggairy88888.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairy88888.domain.BookingPromoCode;
import com.braggairy88888.dto.BookingPromoCodeDTO;
import com.braggairy88888.dto.BookingPromoCodeSearchDTO;
import com.braggairy88888.dto.BookingPromoCodePageDTO;
import com.braggairy88888.service.BookingPromoCodeService;
import com.braggairy88888.dto.common.RequestDTO;
import com.braggairy88888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/bookingPromoCode")
@RestController
public class BookingPromoCodeController {

	private final static Logger logger = LoggerFactory.getLogger(BookingPromoCodeController.class);

	@Autowired
	BookingPromoCodeService bookingPromoCodeService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<BookingPromoCode> getAll() {

		List<BookingPromoCode> bookingPromoCodes = bookingPromoCodeService.findAll();
		
		return bookingPromoCodes;	
	}

	@GetMapping(value = "/{bookingPromoCodeId}")
	@ResponseBody
	public BookingPromoCodeDTO getBookingPromoCode(@PathVariable Integer bookingPromoCodeId) {
		
		return (bookingPromoCodeService.getBookingPromoCodeDTOById(bookingPromoCodeId));
	}

 	@RequestMapping(value = "/addBookingPromoCode", method = RequestMethod.POST)
	public ResponseEntity<?> addBookingPromoCode(@RequestBody BookingPromoCodeDTO bookingPromoCodeDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = bookingPromoCodeService.addBookingPromoCode(bookingPromoCodeDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/bookingPromoCodes")
	public ResponseEntity<BookingPromoCodePageDTO> getBookingPromoCodes(BookingPromoCodeSearchDTO bookingPromoCodeSearchDTO) {
 
		return bookingPromoCodeService.getBookingPromoCodes(bookingPromoCodeSearchDTO);
	}	

	@RequestMapping(value = "/updateBookingPromoCode", method = RequestMethod.POST)
	public ResponseEntity<?> updateBookingPromoCode(@RequestBody BookingPromoCodeDTO bookingPromoCodeDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = bookingPromoCodeService.updateBookingPromoCode(bookingPromoCodeDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
