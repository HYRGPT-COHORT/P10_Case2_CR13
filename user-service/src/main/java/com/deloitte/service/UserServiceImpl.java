package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.entity.User;
import com.deloitte.exception.EmailDoesNotExistsException;
import com.deloitte.exception.UserIdDoesNotExistsException;
import com.deloitte.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	
	@Autowired
	UserRepository userRepository;

	@Autowired
	IssueFeign issueFeign;
	
	
	@Override
	public User signUp(User user) {
		return userRepository.save(user);
	}

	@Override
	public User signIn(String email, String password) {
		User user = userRepository.findByEmailAndPassword( email, password);
		if(user!=null) {
			return user;
		}
		else {
			throw new EmailDoesNotExistsException("Email Id is not exists");
		}
	}



	@Override
	public List<User> getAllUsers() {
		
		return userRepository.findAll();
	}

	@Override
	public User getUserById(int userId) {
		if(!userRepository.existsById(userId)) {
			throw new UserIdDoesNotExistsException("User Id does not exists");
		}

		return userRepository.findById(userId).orElse(null);
	}

	@Override
	public User findByEmailAndPassword(String email, String password) {
		
		return userRepository.findByEmailAndPassword(email, password);
	}

	@Override
	public List<Issue> getIssuesByUserId(int userId) {
		if(!userRepository.existsById(userId)) {
			throw new UserIdDoesNotExistsException("User Id does not exists");
		}
		
		return issueFeign.getIssuesByAssigneeId(userId);
	}
	
}
