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
import com.braggairy88888.dao.DeviceDAO;
import com.braggairy88888.domain.Device;
import com.braggairy88888.dto.DeviceDTO;
import com.braggairy88888.dto.DeviceSearchDTO;
import com.braggairy88888.dto.DevicePageDTO;
import com.braggairy88888.dto.DeviceConvertCriteriaDTO;
import com.braggairy88888.dto.common.RequestDTO;
import com.braggairy88888.dto.common.ResultDTO;
import com.braggairy88888.service.DeviceService;
import com.braggairy88888.util.ControllerUtils;





@Service
public class DeviceServiceImpl extends GenericServiceImpl<Device, Integer> implements DeviceService {

    private final static Logger logger = LoggerFactory.getLogger(DeviceServiceImpl.class);

	@Autowired
	DeviceDAO deviceDao;

	


	@Override
	public GenericDAO<Device, Integer> getDAO() {
		return (GenericDAO<Device, Integer>) deviceDao;
	}
	
	public List<Device> findAll () {
		List<Device> devices = deviceDao.findAll();
		
		return devices;	
		
	}

	public ResultDTO addDevice(DeviceDTO deviceDTO, RequestDTO requestDTO) {

		Device device = new Device();

		device.setDeviceId(deviceDTO.getDeviceId());


		device.setDeviceType(deviceDTO.getDeviceType());


		device.setRegistrationDate(deviceDTO.getRegistrationDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		device = deviceDao.save(device);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Device> getAllDevices(Pageable pageable) {
		return deviceDao.findAll(pageable);
	}

	public Page<Device> getAllDevices(Specification<Device> spec, Pageable pageable) {
		return deviceDao.findAll(spec, pageable);
	}

	public ResponseEntity<DevicePageDTO> getDevices(DeviceSearchDTO deviceSearchDTO) {
	
			Integer deviceId = deviceSearchDTO.getDeviceId(); 
 			String deviceType = deviceSearchDTO.getDeviceType(); 
   			String sortBy = deviceSearchDTO.getSortBy();
			String sortOrder = deviceSearchDTO.getSortOrder();
			String searchQuery = deviceSearchDTO.getSearchQuery();
			Integer page = deviceSearchDTO.getPage();
			Integer size = deviceSearchDTO.getSize();

	        Specification<Device> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, deviceId, "deviceId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, deviceType, "deviceType"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("deviceType")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Device> devices = this.getAllDevices(spec, pageable);
		
		//System.out.println(String.valueOf(devices.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(devices.getTotalPages()));
		
		List<Device> devicesList = devices.getContent();
		
		DeviceConvertCriteriaDTO convertCriteria = new DeviceConvertCriteriaDTO();
		List<DeviceDTO> deviceDTOs = this.convertDevicesToDeviceDTOs(devicesList,convertCriteria);
		
		DevicePageDTO devicePageDTO = new DevicePageDTO();
		devicePageDTO.setDevices(deviceDTOs);
		devicePageDTO.setTotalElements(devices.getTotalElements());
		return ResponseEntity.ok(devicePageDTO);
	}

	public List<DeviceDTO> convertDevicesToDeviceDTOs(List<Device> devices, DeviceConvertCriteriaDTO convertCriteria) {
		
		List<DeviceDTO> deviceDTOs = new ArrayList<DeviceDTO>();
		
		for (Device device : devices) {
			deviceDTOs.add(convertDeviceToDeviceDTO(device,convertCriteria));
		}
		
		return deviceDTOs;

	}
	
	public DeviceDTO convertDeviceToDeviceDTO(Device device, DeviceConvertCriteriaDTO convertCriteria) {
		
		DeviceDTO deviceDTO = new DeviceDTO();
		
		deviceDTO.setDeviceId(device.getDeviceId());

	
		deviceDTO.setDeviceType(device.getDeviceType());

	
		deviceDTO.setRegistrationDate(device.getRegistrationDate());

	

		
		return deviceDTO;
	}

	public ResultDTO updateDevice(DeviceDTO deviceDTO, RequestDTO requestDTO) {
		
		Device device = deviceDao.getById(deviceDTO.getDeviceId());

		device.setDeviceId(ControllerUtils.setValue(device.getDeviceId(), deviceDTO.getDeviceId()));

		device.setDeviceType(ControllerUtils.setValue(device.getDeviceType(), deviceDTO.getDeviceType()));

		device.setRegistrationDate(ControllerUtils.setValue(device.getRegistrationDate(), deviceDTO.getRegistrationDate()));



        device = deviceDao.save(device);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public DeviceDTO getDeviceDTOById(Integer deviceId) {
	
		Device device = deviceDao.getById(deviceId);
			
		
		DeviceConvertCriteriaDTO convertCriteria = new DeviceConvertCriteriaDTO();
		return(this.convertDeviceToDeviceDTO(device,convertCriteria));
	}







}
