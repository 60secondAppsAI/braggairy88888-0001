package com.braggairy88888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy88888.domain.Device;
import com.braggairy88888.dto.DeviceDTO;
import com.braggairy88888.dto.DeviceSearchDTO;
import com.braggairy88888.dto.DevicePageDTO;
import com.braggairy88888.dto.DeviceConvertCriteriaDTO;
import com.braggairy88888.service.GenericService;
import com.braggairy88888.dto.common.RequestDTO;
import com.braggairy88888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DeviceService extends GenericService<Device, Integer> {

	List<Device> findAll();

	ResultDTO addDevice(DeviceDTO deviceDTO, RequestDTO requestDTO);

	ResultDTO updateDevice(DeviceDTO deviceDTO, RequestDTO requestDTO);

    Page<Device> getAllDevices(Pageable pageable);

    Page<Device> getAllDevices(Specification<Device> spec, Pageable pageable);

	ResponseEntity<DevicePageDTO> getDevices(DeviceSearchDTO deviceSearchDTO);
	
	List<DeviceDTO> convertDevicesToDeviceDTOs(List<Device> devices, DeviceConvertCriteriaDTO convertCriteria);

	DeviceDTO getDeviceDTOById(Integer deviceId);







}





