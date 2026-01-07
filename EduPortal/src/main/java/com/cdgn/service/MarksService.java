package com.cdgn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.model.Marks;
import com.cdgn.repository.MarksRepository;

@Service
public class MarksService {
	@Autowired
	private MarksRepository repo;

	public Marks saveMarks(Marks marks) {
		return repo.save(marks);
	}

	public List<Marks> findByStudentId(int id) {
		// TODO Auto-generated method stub
		return repo.findByStudentId(id);
	}

}
