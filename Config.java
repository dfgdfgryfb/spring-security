package com.tcs.security.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class Config {
	
	/*
	@Bean
	protected UserDetailsService userDetailsService() {
		List<UserDetails> users=new ArrayList<>();
		
		users.add(User.withDefaultPasswordEncoder().username("abc").
				password("abc1").roles("user1").build());
		
		users.add(User.withDefaultPasswordEncoder().username("xyz").
				password("xyz1").roles("user2").build());
		users.add(User.withDefaultPasswordEncoder().username("Admin").
				password("admin123").roles("admin").build());
		return new InMemoryUserDetailsManager(users);
	}*/
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Bean
	public DaoAuthenticationProvider authenticate() {
		DaoAuthenticationProvider dp = new DaoAuthenticationProvider(userDetailsService);
		dp.setPasswordEncoder(new BcryptPassword4jPasswordEncoder());
		return dp;
	}
	
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http.authorizeHttpRequests(auth -> auth.requestMatchers("/login","/wel","/register","/WEB-INF/**").permitAll()
				.anyRequest().authenticated())
		.formLogin(form->form.loginPage("/login")
		.loginProcessingUrl("/login").permitAll()
		.defaultSuccessUrl("/sam",true)
		)
.logout(logout->logout
		.permitAll());
		
		return http.build();
		
	}

}
