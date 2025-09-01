package com.braggairy88888.dao;

import java.util.List;

import com.braggairy88888.dao.GenericDAO;
import com.braggairy88888.domain.HostResponse;





public interface HostResponseDAO extends GenericDAO<HostResponse, Integer> {
  
	List<HostResponse> findAll();
	






}


