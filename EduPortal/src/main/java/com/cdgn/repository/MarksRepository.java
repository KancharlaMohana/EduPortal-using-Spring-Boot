package com.cdgn.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cdgn.model.Attendance;
import com.cdgn.model.Marks;

@Repository
public interface MarksRepository extends JpaRepository<Marks, Integer> {

	List<Marks> findByStudentId(int id);
	

}
