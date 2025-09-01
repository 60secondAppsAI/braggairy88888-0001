package com.braggairy88888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy88888.domain.HostVerification;
import com.braggairy88888.dto.HostVerificationDTO;
import com.braggairy88888.dto.HostVerificationSearchDTO;
import com.braggairy88888.dto.HostVerificationPageDTO;
import com.braggairy88888.dto.HostVerificationConvertCriteriaDTO;
import com.braggairy88888.service.GenericService;
import com.braggairy88888.dto.common.RequestDTO;
import com.braggairy88888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostVerificationService extends GenericService<HostVerification, Integer> {

	List<HostVerification> findAll();

	ResultDTO addHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

	ResultDTO updateHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

    Page<HostVerification> getAllHostVerifications(Pageable pageable);

    Page<HostVerification> getAllHostVerifications(Specification<HostVerification> spec, Pageable pageable);

	ResponseEntity<HostVerificationPageDTO> getHostVerifications(HostVerificationSearchDTO hostVerificationSearchDTO);
	
	List<HostVerificationDTO> convertHostVerificationsToHostVerificationDTOs(List<HostVerification> hostVerifications, HostVerificationConvertCriteriaDTO convertCriteria);

	HostVerificationDTO getHostVerificationDTOById(Integer hostVerificationId);







}





