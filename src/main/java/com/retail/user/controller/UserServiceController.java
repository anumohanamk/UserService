package com.retail.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.retail.user.SecurityConfig;
import com.retail.user.pojo.Users;
import com.retail.user.service.UsersService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/user")
public class UserServiceController {

    private final SecurityConfig securityConfig;
    private final UsersService usersService;

    UserServiceController(SecurityConfig securityConfig,UsersService usersService) {
        this.securityConfig = securityConfig;
        this.usersService = usersService;
    }
    
    /**
     * Retrieves user details
     * @param userEmail, email Id of user
     * @return user details if user is found, else 404-Not found
     */

	@GetMapping("/{userEmail}/details")
	public ResponseEntity<?> getUserDetails(@PathVariable String userEmail) {
		System.out.println("getUserDetails"+ userEmail);
		return usersService.getUserDetails(userEmail);
		
	}
	
	/**
	 * Create a new user
	 * @param user, user details
	 * @return created user details
	 */
	@PostMapping("/createUser")
	public ResponseEntity<?> createNewUser(@RequestBody @Valid Users user){
		return usersService.createNewUser(user);
	}
	
	/**
	 * Updating an existing user details
	 * @param user, details needs to be updated
	 * @return 200-OK if updating is successful.
	 */
	@PutMapping("/updateUser")
	public ResponseEntity<?> updateUserDetails(@RequestBody @Valid Users user) {
		return usersService.updateUserDetails(user);
		
	}
	
	
	

	
}
