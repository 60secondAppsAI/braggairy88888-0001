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

import com.braggairy88888.domain.Device;
import com.braggairy88888.dto.DeviceDTO;
import com.braggairy88888.dto.DeviceSearchDTO;
import com.braggairy88888.dto.DevicePageDTO;
import com.braggairy88888.service.DeviceService;
import com.braggairy88888.dto.common.RequestDTO;
import com.braggairy88888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/device")
@RestController
public class DeviceController {

	private final static Logger logger = LoggerFactory.getLogger(DeviceController.class);

	@Autowired
	DeviceService deviceService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Device> getAll() {

		List<Device> devices = deviceService.findAll();
		
		return devices;	
	}

	@GetMapping(value = "/{deviceId}")
	@ResponseBody
	public DeviceDTO getDevice(@PathVariable Integer deviceId) {
		
		return (deviceService.getDeviceDTOById(deviceId));
	}

 	@RequestMapping(value = "/addDevice", method = RequestMethod.POST)
	public ResponseEntity<?> addDevice(@RequestBody DeviceDTO deviceDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = deviceService.addDevice(deviceDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/devices")
	public ResponseEntity<DevicePageDTO> getDevices(DeviceSearchDTO deviceSearchDTO) {
 
		return deviceService.getDevices(deviceSearchDTO);
	}	

	@RequestMapping(value = "/updateDevice", method = RequestMethod.POST)
	public ResponseEntity<?> updateDevice(@RequestBody DeviceDTO deviceDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = deviceService.updateDevice(deviceDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
