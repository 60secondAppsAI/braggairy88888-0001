package com.braggairy88888.dao;

import java.util.List;

import com.braggairy88888.dao.GenericDAO;
import com.braggairy88888.domain.BookingPromoCode;





public interface BookingPromoCodeDAO extends GenericDAO<BookingPromoCode, Integer> {
  
	List<BookingPromoCode> findAll();
	






}


