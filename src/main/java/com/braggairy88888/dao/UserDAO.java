package com.braggairy88888.dao;

import java.util.List;

import com.braggairy88888.dao.GenericDAO;
import com.braggairy88888.domain.User;

import java.util.Optional;




public interface UserDAO extends GenericDAO<User, Integer> {
  
	List<User> findAll();
	






}


