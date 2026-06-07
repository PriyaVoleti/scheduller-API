package com.aproject.springboot.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.aproject.springboot.entity.UserSubjects;

import jakarta.transaction.Transactional;


@Repository
public interface UserSubjectRepository extends CrudRepository<UserSubjects,Long> {
//	@Transactional
//	@Modifying
//	@Query("INSERT INTO UserSubjects(subjectId, userId) VALUES (:subjectId, :userId)")
//	public void insertIntoUserSubject(@Param("subjectId") Long subjectId,@Param("userId") Long user_id);
	
	@Transactional
	@Modifying
	@Query(value="insert into user_subject(subject_id,user_id) values(?1,?2)",nativeQuery=true)
	public void insertIntoUserSubject(Long subjectId,Long user_id);

}
