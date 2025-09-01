package com.braggairy88888.dao;

import java.util.List;

import com.braggairy88888.dao.GenericDAO;
import com.braggairy88888.domain.Review;





public interface ReviewDAO extends GenericDAO<Review, Integer> {
  
	List<Review> findAll();
	






}


