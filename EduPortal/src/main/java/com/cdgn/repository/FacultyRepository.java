package com.cdgn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdgn.model.Faculty;
@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Integer>{

	boolean existsByEmailAndPasswordAndRole(String email, String password, String string);

	Object findByEmailAndPassword(String email, String password);


}
