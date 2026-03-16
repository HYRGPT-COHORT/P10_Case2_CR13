package com.deloitte.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.deloitte.dto.SignUpResponseDto;
import com.deloitte.dto.Issue;
import com.deloitte.dto.LoginDto;
import com.deloitte.entity.User;
import com.deloitte.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserServiceController {
	
	
    private static final Logger logger = LoggerFactory.getLogger(UserServiceController.class);

	
	@Autowired
	UserService userService;
	
//	create a user endpoint
	@PostMapping("${endpoint.user.signup}")
    public ResponseEntity<User> signUp(@RequestBody User user) {
		logger.info("Attempting to sign up user with email: {}", user.getEmail());
        User created = userService.signUp(user);
        if (created !=null) {
        	 logger.info("User successfully created with ID: {}", created.getUserId());
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        }

        else {
        	logger.error("Failed to create user for email: {}", user.getEmail());
        	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
	
//	login endpoint
	@PostMapping("${endpoint.user.login}")
	public ResponseEntity<String> login(@RequestBody LoginDto logInDto) {
		logger.info("Login attempt for email: {}", logInDto.getEmail());
		User loggedIn = userService.signIn(logInDto.getEmail(), logInDto.getPassword());
		if (loggedIn != null) {
			logger.info("Login successful for user: {}", logInDto.getEmail());
            return ResponseEntity.ok("Login successful");
        }
		logger.warn("Invalid login attempt for email: {}", logInDto.getEmail());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	}
	
//	get all users endpoints
	@GetMapping("${endpoint.user.getall}")
	public ResponseEntity<List<User>> getAllUsers(){
		logger.info("Fetching all users from the system");
		 List<User> users = userService.getAllUsers();

	        if (users == null || users.isEmpty()) {
	        	logger.warn("No users found in the database");
	            return ResponseEntity.noContent().build();
	        }
	        return ResponseEntity.ok(users);
		
	}
	
//	get user by id endpoint 
	@GetMapping("${endpoint.user.getbyid}")
	public ResponseEntity<User> getUserById(@PathVariable  int userId) {
		logger.info("Fetching details for User ID: {}", userId);
		User user = userService.getUserById(userId);

        if (user != null) {
            return ResponseEntity.ok(user);
        }
        logger.warn("User with ID: {} not found", userId);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	
//	get issues by userId (internal service communication) 
	@GetMapping("${endpoint.user.getissues}")
	public ResponseEntity<List<Issue>> getIssuesByAssigneeId(@PathVariable int userId){
		 logger.info("Fetching issues assigned to User ID: {}", userId);
		List<Issue> issues = userService.getIssuesByUserId(userId);
		if(issues!=null) {
			 logger.info("Found {} issues for User ID: {}", issues.size(), userId);
			return ResponseEntity.ok(issues);
		}
		logger.error("Could not retrieve issues for User ID: {} (Service returned null)", userId);
		  return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	
}
