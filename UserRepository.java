package com.tcs.security.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tcs.security.entity.User;
@Repository
public interface UserRepository extends JpaRepository<User, String>{
	
	User findByUsername(String username);

}
