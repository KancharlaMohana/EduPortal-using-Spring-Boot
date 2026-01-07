package com.cdgn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.cdgn.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	@Autowired
	private LoginService service;
	@RequestMapping("/loginpage")
	public String enter() {
		return "login";
	}
	@RequestMapping("/login")
	public String login(
	        @RequestParam String email,
	        @RequestParam String password,
	        @RequestParam String role,
	        HttpSession session,
	        Model model) {

	    Object user = service.login(email, password, role);

	    if (user == null) {
	        model.addAttribute("error", "Invalid Credentials");
	        return "login";
	    }

	    session.setAttribute("role", role);

	    if (role.equalsIgnoreCase("student")) {
	        session.setAttribute("student", user);
	        return "studentDashboard";
	    }
	    else if (role.equalsIgnoreCase("admin")) {
	        session.setAttribute("admin", user);
	        return "adminDashboard";
	    }
	    else if (role.equalsIgnoreCase("faculty")) {
	        session.setAttribute("faculty", user);
	        return "facultyDashboard";
	    }

	    return "login";
	}
}
