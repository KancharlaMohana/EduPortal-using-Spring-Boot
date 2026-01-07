package com.cdgn.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdgn.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{
	boolean existsByEmailAndPasswordAndRole(String email, String password, String string);

	Object findByEmailAndPassword(String email, String password);
}
