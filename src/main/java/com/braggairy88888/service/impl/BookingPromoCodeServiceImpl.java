package com.braggairy88888.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggairy88888.dao.GenericDAO;
import com.braggairy88888.service.GenericService;
import com.braggairy88888.service.impl.GenericServiceImpl;
import com.braggairy88888.dao.BookingPromoCodeDAO;
import com.braggairy88888.domain.BookingPromoCode;
import com.braggairy88888.dto.BookingPromoCodeDTO;
import com.braggairy88888.dto.BookingPromoCodeSearchDTO;
import com.braggairy88888.dto.BookingPromoCodePageDTO;
import com.braggairy88888.dto.BookingPromoCodeConvertCriteriaDTO;
import com.braggairy88888.dto.common.RequestDTO;
import com.braggairy88888.dto.common.ResultDTO;
import com.braggairy88888.service.BookingPromoCodeService;
import com.braggairy88888.util.ControllerUtils;





@Service
public class BookingPromoCodeServiceImpl extends GenericServiceImpl<BookingPromoCode, Integer> implements BookingPromoCodeService {

    private final static Logger logger = LoggerFactory.getLogger(BookingPromoCodeServiceImpl.class);

	@Autowired
	BookingPromoCodeDAO bookingPromoCodeDao;

	


	@Override
	public GenericDAO<BookingPromoCode, Integer> getDAO() {
		return (GenericDAO<BookingPromoCode, Integer>) bookingPromoCodeDao;
	}
	
	public List<BookingPromoCode> findAll () {
		List<BookingPromoCode> bookingPromoCodes = bookingPromoCodeDao.findAll();
		
		return bookingPromoCodes;	
		
	}

	public ResultDTO addBookingPromoCode(BookingPromoCodeDTO bookingPromoCodeDTO, RequestDTO requestDTO) {

		BookingPromoCode bookingPromoCode = new BookingPromoCode();

		bookingPromoCode.setBookingPromoCodeId(bookingPromoCodeDTO.getBookingPromoCodeId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		bookingPromoCode = bookingPromoCodeDao.save(bookingPromoCode);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<BookingPromoCode> getAllBookingPromoCodes(Pageable pageable) {
		return bookingPromoCodeDao.findAll(pageable);
	}

	public Page<BookingPromoCode> getAllBookingPromoCodes(Specification<BookingPromoCode> spec, Pageable pageable) {
		return bookingPromoCodeDao.findAll(spec, pageable);
	}

	public ResponseEntity<BookingPromoCodePageDTO> getBookingPromoCodes(BookingPromoCodeSearchDTO bookingPromoCodeSearchDTO) {
	
			Integer bookingPromoCodeId = bookingPromoCodeSearchDTO.getBookingPromoCodeId(); 
 			String sortBy = bookingPromoCodeSearchDTO.getSortBy();
			String sortOrder = bookingPromoCodeSearchDTO.getSortOrder();
			String searchQuery = bookingPromoCodeSearchDTO.getSearchQuery();
			Integer page = bookingPromoCodeSearchDTO.getPage();
			Integer size = bookingPromoCodeSearchDTO.getSize();

	        Specification<BookingPromoCode> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, bookingPromoCodeId, "bookingPromoCodeId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<BookingPromoCode> bookingPromoCodes = this.getAllBookingPromoCodes(spec, pageable);
		
		//System.out.println(String.valueOf(bookingPromoCodes.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(bookingPromoCodes.getTotalPages()));
		
		List<BookingPromoCode> bookingPromoCodesList = bookingPromoCodes.getContent();
		
		BookingPromoCodeConvertCriteriaDTO convertCriteria = new BookingPromoCodeConvertCriteriaDTO();
		List<BookingPromoCodeDTO> bookingPromoCodeDTOs = this.convertBookingPromoCodesToBookingPromoCodeDTOs(bookingPromoCodesList,convertCriteria);
		
		BookingPromoCodePageDTO bookingPromoCodePageDTO = new BookingPromoCodePageDTO();
		bookingPromoCodePageDTO.setBookingPromoCodes(bookingPromoCodeDTOs);
		bookingPromoCodePageDTO.setTotalElements(bookingPromoCodes.getTotalElements());
		return ResponseEntity.ok(bookingPromoCodePageDTO);
	}

	public List<BookingPromoCodeDTO> convertBookingPromoCodesToBookingPromoCodeDTOs(List<BookingPromoCode> bookingPromoCodes, BookingPromoCodeConvertCriteriaDTO convertCriteria) {
		
		List<BookingPromoCodeDTO> bookingPromoCodeDTOs = new ArrayList<BookingPromoCodeDTO>();
		
		for (BookingPromoCode bookingPromoCode : bookingPromoCodes) {
			bookingPromoCodeDTOs.add(convertBookingPromoCodeToBookingPromoCodeDTO(bookingPromoCode,convertCriteria));
		}
		
		return bookingPromoCodeDTOs;

	}
	
	public BookingPromoCodeDTO convertBookingPromoCodeToBookingPromoCodeDTO(BookingPromoCode bookingPromoCode, BookingPromoCodeConvertCriteriaDTO convertCriteria) {
		
		BookingPromoCodeDTO bookingPromoCodeDTO = new BookingPromoCodeDTO();
		
		bookingPromoCodeDTO.setBookingPromoCodeId(bookingPromoCode.getBookingPromoCodeId());

	

		
		return bookingPromoCodeDTO;
	}

	public ResultDTO updateBookingPromoCode(BookingPromoCodeDTO bookingPromoCodeDTO, RequestDTO requestDTO) {
		
		BookingPromoCode bookingPromoCode = bookingPromoCodeDao.getById(bookingPromoCodeDTO.getBookingPromoCodeId());

		bookingPromoCode.setBookingPromoCodeId(ControllerUtils.setValue(bookingPromoCode.getBookingPromoCodeId(), bookingPromoCodeDTO.getBookingPromoCodeId()));



        bookingPromoCode = bookingPromoCodeDao.save(bookingPromoCode);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public BookingPromoCodeDTO getBookingPromoCodeDTOById(Integer bookingPromoCodeId) {
	
		BookingPromoCode bookingPromoCode = bookingPromoCodeDao.getById(bookingPromoCodeId);
			
		
		BookingPromoCodeConvertCriteriaDTO convertCriteria = new BookingPromoCodeConvertCriteriaDTO();
		return(this.convertBookingPromoCodeToBookingPromoCodeDTO(bookingPromoCode,convertCriteria));
	}







}
