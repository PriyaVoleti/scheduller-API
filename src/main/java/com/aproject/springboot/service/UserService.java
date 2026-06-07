package com.aproject.springboot.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.aproject.springboot.dto.UserDto;
import com.aproject.springboot.entity.Users;
import com.aproject.springboot.repository.UserRepository;
import com.aproject.springboot.security.CustomUserDetails;

import jakarta.transaction.Transactional;
 
@Service
@Transactional
public class UserService implements UserDetailsService, UserServiceDeclarations{
	@Autowired
	private UserRepository userDao;
	public List<UserDto> getUsers(){
		return userDao.findAllUserDtos();
	}
 
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		Users appUser = userDao.findByEmail(email);
		if(appUser==null) 
			throw new UsernameNotFoundException("no user exists!");
 
		return new CustomUserDetails(appUser);
	}
}