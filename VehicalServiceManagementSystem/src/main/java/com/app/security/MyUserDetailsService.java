package com.app.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.entity.Users;
import com.app.repository.UsersRepository;
//@service
public class MyUserDetailsService implements UserDetailsService{
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private UsersRepository userRepo;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		System.err.println("email: "+email);
		Users user = userRepo.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Username not found"));
		
		UserDetails user1 = User.builder()
							.username(user.getEmail())	
							.password(user.getPassword())
							.build();
				
		return user1;
	}

}
