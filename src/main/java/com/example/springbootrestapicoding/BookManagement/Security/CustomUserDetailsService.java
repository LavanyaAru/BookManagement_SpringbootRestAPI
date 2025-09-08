package com.example.springbootrestapicoding.BookManagement.Security;

import java.util.*;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.springbootrestapicoding.BookManagement.Model.User;
import com.example.springbootrestapicoding.BookManagement.Repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {


			private final UserRepository userRepository;
			
			public CustomUserDetailsService(UserRepository userRepository) {
			this.userRepository = userRepository;
			}
			
			
			@Override
			public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
			User user = userRepository.findByUsername(username)
			.orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
			
			
			Collection<? extends GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()));
			
			return new org.springframework.security.core.userdetails.User(
					user.getUsername(),
					user.getPassword(),
					authorities
					);
			}
}
