package com.cdgn.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.model.Faculty;
import com.cdgn.model.Student;
import com.cdgn.repository.FacultyRepository;
@Service
public class FacultyService {
	@Autowired
	private FacultyRepository repo;
	public Faculty saveFaculty(Faculty faculty) {
		return repo.save(faculty);
	}
	public boolean login(String email, String password) {
		return repo.existsByEmailAndPasswordAndRole(email, password, "faculty");
	}
	public Faculty findById(int id) {
		return repo.findById(id).orElse(null);
	}
	public void deleteById(int id) {
		repo.deleteById(id);
	}
	public List<Faculty> findAll() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}
}