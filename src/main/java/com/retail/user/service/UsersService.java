package com.retail.user.service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.retail.user.pojo.Users;
import com.retail.user.repo.UserRepository;

@Service
public class UsersService {
	
	@Autowired
	UserRepository userRepository;
	
	
	public ResponseEntity<String> updateUserDetails(Users users) {
				
		return userRepository.findById(users.getUserEmail()).map(existingUsers->{
			existingUsers.setAddress(users.getAddress());
			existingUsers.setContactNumber(users.getContactNumber());
			userRepository.save(existingUsers);
			return new ResponseEntity<>("User Updated Successfully",HttpStatus.OK);
		}).orElseGet(()-> {return new ResponseEntity<>("User not found",HttpStatus.NOT_FOUND);});

		

		
	}
	
	public ResponseEntity<String> createNewUser(Users users) {
		
		
		if(!userRepository.existsById(users.getUserEmail())){
			String userID = "USR_"+UUID.randomUUID();
			users.setUserID(userID);
			users.setCreatedAt(new Date());
			users = userRepository.save(users);
			return new ResponseEntity<>("User "+users.getUserID() +" Created Successfully ",HttpStatus.ACCEPTED);
		}else
			return new ResponseEntity<>("User "+users.getUserEmail() +"  Already Present",HttpStatus.BAD_REQUEST);
	}
	
	public ResponseEntity<?> getUserDetails(String userEmail){
		
		return userRepository.findById(userEmail).map(user-> { return new ResponseEntity<>(user,HttpStatus.OK);}).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}

}
