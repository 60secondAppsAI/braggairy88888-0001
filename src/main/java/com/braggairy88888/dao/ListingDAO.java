package com.braggairy88888.dao;

import java.util.List;

import com.braggairy88888.dao.GenericDAO;
import com.braggairy88888.domain.Listing;





public interface ListingDAO extends GenericDAO<Listing, Integer> {
  
	List<Listing> findAll();
	






}


