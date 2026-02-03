package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.User;

@Repository
public interface UserRepository  extends JpaRepository <User,Integer>{
	
	public User findByUsername(String username);
	
	//registration this method check user can not enter same username  again and again
	
	//in login  ,It chceks username alredy exists or not 
	//if yes then username valid

}
