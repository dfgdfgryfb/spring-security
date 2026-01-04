package com.tcs.security.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {
	@RequestMapping("/msg")
	public String getapi() {
		return "welcome to the security page";
	}
	
	/*public static void main(String[] args) {
		PasswordEncoder p = new BcryptPassword4jPasswordEncoder();
		String password = "abcd123";
		String encryPassword = p.encode(password);
		System.out.println(encryPassword);
	}*/

}
