package com.aproject.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aproject.springboot.entity.Subjects;

@Repository
public interface SubjectRepository extends JpaRepository<Subjects,Long> {

}
