package com.cdgn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.cdgn.model.Marks;
import com.cdgn.model.Student;
import com.cdgn.service.MarksService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MarksController {
	@Autowired
	private MarksService service;
	@RequestMapping("/addMar")
	public String addMark() {
		return "addMarks";
	}
	
	@RequestMapping("/addMarkspage")
	public ModelAndView addMarks(@ModelAttribute Marks marks) {
		Marks m = service.saveMarks(marks);
		ModelAndView mav = new ModelAndView("addMarks");
		if(m != null) {
			mav.addObject("status","Student registered successfully.....");
			return mav;
		}
		else {
			mav.addObject("status","Transaction failed");
			return mav;
		}
	}
	@RequestMapping("/viewMarks")
    public ModelAndView viewMarks(HttpSession session) {

        Student student = (Student) session.getAttribute("student");

        ModelAndView mav = new ModelAndView("viewMarks");

        if (student == null) {
            mav.setViewName("login");
            return mav;
        }

        int studentId = student.getId();

        List<Marks> list =
                service.findByStudentId(studentId);

        mav.addObject("marksList", list);
        return mav;
    }
}
