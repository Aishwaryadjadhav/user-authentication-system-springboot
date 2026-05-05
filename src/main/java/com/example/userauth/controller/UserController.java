package com.example.userauth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.userauth.entity.User;
import com.example.userauth.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService service;
	
	@PostMapping("/signup")
	public String signup(@RequestBody User user) {
		return service.Register(user);
		
	}
	
	@PostMapping("/login")
	public String login(@RequestBody User user) {
		return service.Login(user.getEmail(), user.getPassword());
		
	}
	

}
