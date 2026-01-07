package com.cdgn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.cdgn.model.Student;
import com.cdgn.service.StudentService;

import jakarta.servlet.http.HttpSession;
@Controller
public class StudentController {
	@Autowired
	private StudentService service;
	@RequestMapping("/studentDashboard")
    public String studentDashboard() {
        return "studentDashboard";
    }
	@RequestMapping("/Studentregisteration")
	public String registerStudentPage() {
	    return "registerStudent";
	}
	@RequestMapping("/viewAllStu")
	public ModelAndView viewAllStudents() {
	    List<Student> list = service.findAll();
	    ModelAndView mav = new ModelAndView("viewAllStudents");
	    mav.addObject("students", list);
	    return mav;
	}
	@RequestMapping("/registerStudent")
	public ModelAndView saveEmployee(@ModelAttribute Student student) {
		Student emp = service.saveStudent(student);
		ModelAndView mav = new ModelAndView("login");
		if(emp != null) {
			mav.addObject("status","Student registered successfully.....");
			return mav;
		}
		else {
			mav.addObject("status","Transaction failed");
			return mav;
		}
	}
	@RequestMapping("/stulogout")
	public String logoutPage(HttpSession session) {
		session.invalidate();
		return "login";
	}
	@RequestMapping("/deleteStudent")
	public ModelAndView deleteById(@RequestParam int id) {
		service.deleteById(id);
		ModelAndView mav = new ModelAndView("redirect:/viewAllStu");
		return mav;
	}
	@RequestMapping("/editStudent")
	public ModelAndView editStudent(@RequestParam int id) {
	    Student student = service.findById(id);
	    return new ModelAndView("updateStudent", "student", student);
	}
	@RequestMapping("/updateStudent")
	public String updateStudent(@ModelAttribute Student student) {
	    service.saveStudent(student);
	    return "redirect:/viewAllStu";
	}
}
