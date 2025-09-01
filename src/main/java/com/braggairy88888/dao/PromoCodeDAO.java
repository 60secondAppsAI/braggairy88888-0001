package com.braggairy88888.dao;

import java.util.List;

import com.braggairy88888.dao.GenericDAO;
import com.braggairy88888.domain.PromoCode;





public interface PromoCodeDAO extends GenericDAO<PromoCode, Integer> {
  
	List<PromoCode> findAll();
	






}


