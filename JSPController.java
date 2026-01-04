package com.tcs.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.tcs.security.entity.User;
import com.tcs.security.service.UserService;



@Controller
public class JSPController {
	
	@Autowired
	UserService userService;
	
	@RequestMapping("/sam")
	public String getJSPPage() {
		return "sample";
	}
	@RequestMapping("/login")
	public String getLogin() {
		return "login";
	}
	
	@RequestMapping("/wel")
	public String getWel() {
		return "wel";
	}
	
	@RequestMapping("/register")
	public String getRegister(Model model) {
		model.addAttribute("user",new User());	
		return "register";
	}
	
	@RequestMapping(value="/register",method=RequestMethod.POST)
	public String getregisterData(@ModelAttribute("user") User user,Model model) {
		 BcryptPassword4jPasswordEncoder b= new BcryptPassword4jPasswordEncoder();
		 String encodePassword = b.encode(user.getPassword());
		user.setPassword(encodePassword);
		userService.save(user);
		return "wel";
	}
	
	

}
