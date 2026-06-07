package com.aproject.springboot.controller;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
 
import com.aproject.springboot.repository.UserRepository;
import com.aproject.springboot.dto.Credentials;
import com.aproject.springboot.entity.Users;
import com.aproject.springboot.security.JwtUtil;
 
@RestController
public class AuthController {
 
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@PostMapping("/signin")
	public ResponseEntity<?> authenticate(@RequestBody Credentials cred){
		try {
			System.out.println(cred);
		Authentication auth = new UsernamePasswordAuthenticationToken(cred.getEmail(), cred.getPassword());
		System.out.println("Authentication");
		auth = authManager.authenticate(auth);
		System.out.println("after auth "+ auth);
		String token = jwtUtil.createToken(auth);
		System.out.println(token);
		return ResponseEntity.ok(token);
		}
		catch(BadCredentialsException e){
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
		}catch(AuthenticationException e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private UserRepository appUserDao;
	
	@PostMapping("/signup")
	public Users registerUser(@RequestBody Users newUser) {
		System.out.println(newUser);
		String encPassword=passwordEncoder.encode(newUser.getPassword());
		newUser.setPassword(encPassword);
		appUserDao.save(newUser);
		return newUser;
	}
}