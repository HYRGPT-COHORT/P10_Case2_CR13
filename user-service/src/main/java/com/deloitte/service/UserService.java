package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.Issue;
import com.deloitte.dto.ResponseBody;
import com.deloitte.entity.User;

public interface UserService {
	User signUp(User user);
	User signIn(String email , String password );
//	User FindByNameEmailPasswordRole(String name,String email , String password , String role);
	User findByEmailAndPassword(String email , String password);
	
	List<User> getAllUsers();
	 
	User getUserById(int userId);
	
	List<Issue> getIssuesByUserId(int userId);
 
}

