package com.cdgn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.model.Admin;
import com.cdgn.repository.AdminRepository;
@Service
public class AdminService {
	@Autowired
	private AdminRepository repo;
	public Admin saveAdmin(Admin admin) {
		return repo.save(admin);
	}
	public boolean login(String email, String password) {
		return repo.existsByEmailAndPasswordAndRole(email, password, "admin");
	}

}
