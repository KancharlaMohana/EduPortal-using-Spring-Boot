package com.cdgn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.repository.AdminRepository;
import com.cdgn.repository.FacultyRepository;
import com.cdgn.repository.StudentRepository;

@Service
public class LoginService {
	 @Autowired
	    private AdminRepository adminRepo;

	    @Autowired
	    private FacultyRepository facultyRepo;

	    @Autowired
	    private StudentRepository studentRepo;

	    public Object login(String email, String password, String role) {

	        if (role.equals("admin")) {
	            return adminRepo.findByEmailAndPassword(email, password);
	        }
	        else if (role.equals("faculty")) {
	            return facultyRepo.findByEmailAndPassword(email, password);
	        }
	        else if (role.equals("student")) {
	            return studentRepo.findByEmailAndPassword(email, password);
	        }
	        else {
	            return null;
	        }
	    }
	
}
