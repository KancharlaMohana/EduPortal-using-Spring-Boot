package com.cdgn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.cdgn.model.Attendance;
import com.cdgn.model.Student;
import com.cdgn.service.AttendanceService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AttendanceController {
	@Autowired
	private AttendanceService service;
	
	// Show Add Attendance page
    @RequestMapping("/addAtt")
    public String addAttendancePage() {
        return "addAttendance";
    }
    // Save attendance
    @RequestMapping("/addAttendancepage")
    public ModelAndView saveAttendance(@ModelAttribute Attendance attendance) {
    	Attendance att = service.saveAttendance(attendance);
		ModelAndView mav = new ModelAndView("addAttendance");
		if(att != null) {
			mav.addObject("status","Student registered successfully.....");
			return mav;
		}
		else {
			mav.addObject("status","Transaction failed");
			return mav;
		}
    }
    @RequestMapping("/viewStuAttendance")
    public ModelAndView viewAttendance(HttpSession session) {

        Student student = (Student) session.getAttribute("student");

        ModelAndView mav = new ModelAndView("viewAttendence");

        if (student == null) {
            mav.setViewName("login");
            return mav;
        }

        List<Attendance> list =
                service.findByStudentId(student.getId());

        mav.addObject("stulist", list);
        return mav;
    }

}
