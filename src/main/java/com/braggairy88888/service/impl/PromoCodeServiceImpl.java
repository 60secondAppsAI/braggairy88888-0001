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
import com.braggairy88888.dao.PromoCodeDAO;
import com.braggairy88888.domain.PromoCode;
import com.braggairy88888.dto.PromoCodeDTO;
import com.braggairy88888.dto.PromoCodeSearchDTO;
import com.braggairy88888.dto.PromoCodePageDTO;
import com.braggairy88888.dto.PromoCodeConvertCriteriaDTO;
import com.braggairy88888.dto.common.RequestDTO;
import com.braggairy88888.dto.common.ResultDTO;
import com.braggairy88888.service.PromoCodeService;
import com.braggairy88888.util.ControllerUtils;





@Service
public class PromoCodeServiceImpl extends GenericServiceImpl<PromoCode, Integer> implements PromoCodeService {

    private final static Logger logger = LoggerFactory.getLogger(PromoCodeServiceImpl.class);

	@Autowired
	PromoCodeDAO promoCodeDao;

	


	@Override
	public GenericDAO<PromoCode, Integer> getDAO() {
		return (GenericDAO<PromoCode, Integer>) promoCodeDao;
	}
	
	public List<PromoCode> findAll () {
		List<PromoCode> promoCodes = promoCodeDao.findAll();
		
		return promoCodes;	
		
	}

	public ResultDTO addPromoCode(PromoCodeDTO promoCodeDTO, RequestDTO requestDTO) {

		PromoCode promoCode = new PromoCode();

		promoCode.setPromoCodeId(promoCodeDTO.getPromoCodeId());


		promoCode.setCode(promoCodeDTO.getCode());


		promoCode.setDiscountPercentage(promoCodeDTO.getDiscountPercentage());


		promoCode.setExpiryDate(promoCodeDTO.getExpiryDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		promoCode = promoCodeDao.save(promoCode);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PromoCode> getAllPromoCodes(Pageable pageable) {
		return promoCodeDao.findAll(pageable);
	}

	public Page<PromoCode> getAllPromoCodes(Specification<PromoCode> spec, Pageable pageable) {
		return promoCodeDao.findAll(spec, pageable);
	}

	public ResponseEntity<PromoCodePageDTO> getPromoCodes(PromoCodeSearchDTO promoCodeSearchDTO) {
	
			Integer promoCodeId = promoCodeSearchDTO.getPromoCodeId(); 
 			String code = promoCodeSearchDTO.getCode(); 
    			String sortBy = promoCodeSearchDTO.getSortBy();
			String sortOrder = promoCodeSearchDTO.getSortOrder();
			String searchQuery = promoCodeSearchDTO.getSearchQuery();
			Integer page = promoCodeSearchDTO.getPage();
			Integer size = promoCodeSearchDTO.getSize();

	        Specification<PromoCode> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, promoCodeId, "promoCodeId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, code, "code"); 
			
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("code")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<PromoCode> promoCodes = this.getAllPromoCodes(spec, pageable);
		
		//System.out.println(String.valueOf(promoCodes.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(promoCodes.getTotalPages()));
		
		List<PromoCode> promoCodesList = promoCodes.getContent();
		
		PromoCodeConvertCriteriaDTO convertCriteria = new PromoCodeConvertCriteriaDTO();
		List<PromoCodeDTO> promoCodeDTOs = this.convertPromoCodesToPromoCodeDTOs(promoCodesList,convertCriteria);
		
		PromoCodePageDTO promoCodePageDTO = new PromoCodePageDTO();
		promoCodePageDTO.setPromoCodes(promoCodeDTOs);
		promoCodePageDTO.setTotalElements(promoCodes.getTotalElements());
		return ResponseEntity.ok(promoCodePageDTO);
	}

	public List<PromoCodeDTO> convertPromoCodesToPromoCodeDTOs(List<PromoCode> promoCodes, PromoCodeConvertCriteriaDTO convertCriteria) {
		
		List<PromoCodeDTO> promoCodeDTOs = new ArrayList<PromoCodeDTO>();
		
		for (PromoCode promoCode : promoCodes) {
			promoCodeDTOs.add(convertPromoCodeToPromoCodeDTO(promoCode,convertCriteria));
		}
		
		return promoCodeDTOs;

	}
	
	public PromoCodeDTO convertPromoCodeToPromoCodeDTO(PromoCode promoCode, PromoCodeConvertCriteriaDTO convertCriteria) {
		
		PromoCodeDTO promoCodeDTO = new PromoCodeDTO();
		
		promoCodeDTO.setPromoCodeId(promoCode.getPromoCodeId());

	
		promoCodeDTO.setCode(promoCode.getCode());

	
		promoCodeDTO.setDiscountPercentage(promoCode.getDiscountPercentage());

	
		promoCodeDTO.setExpiryDate(promoCode.getExpiryDate());

	

		
		return promoCodeDTO;
	}

	public ResultDTO updatePromoCode(PromoCodeDTO promoCodeDTO, RequestDTO requestDTO) {
		
		PromoCode promoCode = promoCodeDao.getById(promoCodeDTO.getPromoCodeId());

		promoCode.setPromoCodeId(ControllerUtils.setValue(promoCode.getPromoCodeId(), promoCodeDTO.getPromoCodeId()));

		promoCode.setCode(ControllerUtils.setValue(promoCode.getCode(), promoCodeDTO.getCode()));

		promoCode.setDiscountPercentage(ControllerUtils.setValue(promoCode.getDiscountPercentage(), promoCodeDTO.getDiscountPercentage()));

		promoCode.setExpiryDate(ControllerUtils.setValue(promoCode.getExpiryDate(), promoCodeDTO.getExpiryDate()));



        promoCode = promoCodeDao.save(promoCode);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PromoCodeDTO getPromoCodeDTOById(Integer promoCodeId) {
	
		PromoCode promoCode = promoCodeDao.getById(promoCodeId);
			
		
		PromoCodeConvertCriteriaDTO convertCriteria = new PromoCodeConvertCriteriaDTO();
		return(this.convertPromoCodeToPromoCodeDTO(promoCode,convertCriteria));
	}







}
