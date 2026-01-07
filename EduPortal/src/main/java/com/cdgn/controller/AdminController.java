package com.cdgn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.cdgn.model.Admin;
import com.cdgn.service.AdminService;

import jakarta.servlet.http.HttpSession;
@Controller
public class AdminController {
	@Autowired
	private AdminService service;
	@RequestMapping("/home")
	public String getIndex() {
		return "index";
	}
	@RequestMapping("/registerSelect")
	public String selectRegisteration() {
		return "registerSelect";
	}
	@RequestMapping("/adminDashboard")
	public String admiDash(){
		return "adminDashboard";
	}
	@RequestMapping("/Adminregisteration")
	public String registerStudentPage() {
	    return "registerAdmin";
	}
	@RequestMapping("/registerAdmin")
	public ModelAndView saveEmployee(@ModelAttribute Admin admin) {
		Admin emp = service.saveAdmin(admin);
		ModelAndView mav = new ModelAndView("login");
		if(emp != null) {
			mav.addObject("status","Faculty registered successfully.....");
			return mav;
		}
		else {
			mav.addObject("status","Transaction failed");
			return mav;
		}
	}
	@RequestMapping("/admlogout")
	public String logoutPage(HttpSession session) {
		session.invalidate();
		return "login";
	}
}
