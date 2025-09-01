package com.braggairy88888.dao;

import java.util.List;

import com.braggairy88888.dao.GenericDAO;
import com.braggairy88888.domain.Device;





public interface DeviceDAO extends GenericDAO<Device, Integer> {
  
	List<Device> findAll();
	






}


