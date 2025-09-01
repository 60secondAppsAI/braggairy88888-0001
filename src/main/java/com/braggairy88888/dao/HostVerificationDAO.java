package com.braggairy88888.dao;

import java.util.List;

import com.braggairy88888.dao.GenericDAO;
import com.braggairy88888.domain.HostVerification;





public interface HostVerificationDAO extends GenericDAO<HostVerification, Integer> {
  
	List<HostVerification> findAll();
	






}


