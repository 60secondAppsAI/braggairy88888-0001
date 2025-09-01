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

import com.braggairy88888.domain.PromoCode;
import com.braggairy88888.dto.PromoCodeDTO;
import com.braggairy88888.dto.PromoCodeSearchDTO;
import com.braggairy88888.dto.PromoCodePageDTO;
import com.braggairy88888.service.PromoCodeService;
import com.braggairy88888.dto.common.RequestDTO;
import com.braggairy88888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/promoCode")
@RestController
public class PromoCodeController {

	private final static Logger logger = LoggerFactory.getLogger(PromoCodeController.class);

	@Autowired
	PromoCodeService promoCodeService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PromoCode> getAll() {

		List<PromoCode> promoCodes = promoCodeService.findAll();
		
		return promoCodes;	
	}

	@GetMapping(value = "/{promoCodeId}")
	@ResponseBody
	public PromoCodeDTO getPromoCode(@PathVariable Integer promoCodeId) {
		
		return (promoCodeService.getPromoCodeDTOById(promoCodeId));
	}

 	@RequestMapping(value = "/addPromoCode", method = RequestMethod.POST)
	public ResponseEntity<?> addPromoCode(@RequestBody PromoCodeDTO promoCodeDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = promoCodeService.addPromoCode(promoCodeDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/promoCodes")
	public ResponseEntity<PromoCodePageDTO> getPromoCodes(PromoCodeSearchDTO promoCodeSearchDTO) {
 
		return promoCodeService.getPromoCodes(promoCodeSearchDTO);
	}	

	@RequestMapping(value = "/updatePromoCode", method = RequestMethod.POST)
	public ResponseEntity<?> updatePromoCode(@RequestBody PromoCodeDTO promoCodeDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = promoCodeService.updatePromoCode(promoCodeDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
