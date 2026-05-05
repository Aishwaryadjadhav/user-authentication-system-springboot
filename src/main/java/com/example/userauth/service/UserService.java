package com.example.userauth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.userauth.entity.User;
import com.example.userauth.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository repo;
	
	public String Register(User user) {
		repo.save(user);
		return "user registered";
	}
	
	public String Login(String email, String password) {
		 User user = repo.findByEmail(email);
		 if(user != null && user.getPassword().equals(password)) {
			 return "login success";
		 }
		return "invalid data";
		
	}
	
}
