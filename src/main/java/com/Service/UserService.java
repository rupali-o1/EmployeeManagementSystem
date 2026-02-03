package com.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DTO.UserDto;
import com.Entity.User;
import com.Repository.UserRepository;

	@Service
	public class UserService {

	    @Autowired
	    UserRepository uresp;
	    
	    //Registrion user
	    //if username are alredy exists retun msg alery exists 
	    // if username not exists then regitrstion sucessfull
	    public String registration(User u)
	    {
	    	User existinguser = uresp.findByUsername(u.getUsername());
	    	if(existinguser!=null)
	    	{
	    		return "This username alredy exists please select anather one";
	    	}
	    	else
	    	{
	    		uresp.save(u);
	    		return "Registration sucessfull";
	    	}
	    }

	   //Login  user 
	   //if username or password both match then return existing user 
	    public User Login(UserDto dto)
	    {
	    	User existinguser=uresp.findByUsername(dto.getUsername());
	    	if(existinguser!=null)
	    	{
	    		if(existinguser.getPassword().equals(dto.getPassword()))
	    		{
	    			return existinguser;
	    		}
	    		else
	    		{
	    			return null;
	    		}
	    	}
	    	else
	    	{
	    		return null;
	    	}
	    }
	     



}