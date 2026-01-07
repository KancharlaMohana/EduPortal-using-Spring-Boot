package com.cdgn.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.model.Student;
import com.cdgn.repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	private StudentRepository repo;
	public Student saveStudent(Student student) {
		return repo.save(student);
	}
	public boolean login(String email, String password) {
		return repo.existsByEmailAndPasswordAndRole(email, password, "student");
	}
	public List<Student> findAll() {
		return repo.findAll();
	}
	public void deleteById(int id) {
		repo.deleteById(id);
	}
	public Student findById(int id) {
		return repo.findById(id).orElse(null);
	}
}
