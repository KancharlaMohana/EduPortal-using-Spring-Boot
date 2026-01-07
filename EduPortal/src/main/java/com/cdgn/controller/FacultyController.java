package com.cdgn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.cdgn.model.Faculty;
import com.cdgn.model.Student;
import com.cdgn.service.FacultyService;

import jakarta.servlet.http.HttpSession;
@Controller
public class FacultyController {
	@Autowired
	private FacultyService service;
	@RequestMapping("/facultyDashboard")
    public String facultyDashboard() {
        return "facultyDashboard";
    }
	@RequestMapping("/Facultyregisteration")
	public String registerStudentPage() {
	    return "registerFaculty";
	}
	@RequestMapping("/addAttendance")
    public String addAttendance() {
        return "addAttendance";
    }
	@RequestMapping("/registerFaculty")
	public ModelAndView saveFaculty(@ModelAttribute Faculty faculty) {
		Faculty emp = service.saveFaculty(faculty);
		ModelAndView mav = new ModelAndView("login.jsp");
		if(emp != null) {
			mav.addObject("status","Faculty registered successfully.....");
			return mav;
		}
		else {
			mav.addObject("status","Transaction failed");
			return mav;
		}
	}
	@RequestMapping("/faclogout")
	public String logoutPage(HttpSession session) {
		session.invalidate();
		return "login";
	}
	@RequestMapping("/viewAllFac")
	public ModelAndView viewAllFaculty() {
		List<Faculty> list = service.findAll();
	    ModelAndView mav = new ModelAndView("viewAllFaculty");
	    mav.addObject("facultyList", list);
	    return mav;
	}
	@RequestMapping("/editFaculty")
	public ModelAndView editFaculty(@RequestParam int id) {
	    Faculty faculty = service.findById(id);
	    return new ModelAndView("updateFaculty", "faculty", faculty);
	}
	@RequestMapping("/updateFaculty")
	public String updateFaculty(@ModelAttribute Faculty faculty) {
	    service.saveFaculty(faculty);
	    return "redirect:/viewAllFac";
	}
	@RequestMapping("/deleteFaculty")
	public ModelAndView deleteById(@RequestParam int id) {
		service.deleteById(id);
		ModelAndView mav = new ModelAndView("redirect:/viewAllFac");
		return mav;
	}
}
