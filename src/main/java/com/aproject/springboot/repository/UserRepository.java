package com.aproject.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.aproject.springboot.dto.UserDto;
import com.aproject.springboot.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users,Long> {
	
	@Query("SELECT new com.aproject.springboot.dto.UserDto(u.uId, u.userName) FROM Users u")
    List<UserDto> findAllUserDtos();
	
	Users findByEmail(String email);

}
