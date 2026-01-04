package com.tcs.security.entity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table
public class User implements UserDetails{
	@Id
	public String username;
	
	@Column
	public String password;
	
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getDetails() {
		return details;
	}

	public String getCpassword() {
		return cpassword;
	}

	public void setCpassword(String cpassword) {
		this.cpassword = cpassword;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	@Column
	public String details;
	
	private String cpassword;
	
	
	
	@Override
	public Collection<? extends GrantedAuthority>getAuthorities(){
		
		List<GrantedAuthority> list= new ArrayList<>();
		list.add(new SimpleGrantedAuthority("ADMIN"));
		return list;
		
	}

}
