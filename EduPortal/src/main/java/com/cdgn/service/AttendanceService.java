package com.cdgn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.model.Attendance;
import com.cdgn.repository.AttendanceRepository;

@Service
public class AttendanceService {
	@Autowired
	private AttendanceRepository repo;
	
	 public Attendance saveAttendance(Attendance attendance) {
	       return repo.save(attendance);
	 }
	 public List<Attendance> findByStudentId(int id) {
		// TODO Auto-generated method stub
		 return repo.findByStudentId(id);
	 }
}
