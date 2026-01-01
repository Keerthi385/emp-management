package com.emp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.emp.model.Emp;
import com.emp.service.EmpService;

import jakarta.servlet.http.HttpSession;

@Controller
public class EmpController {
	
	@Autowired
	private EmpService service;
	
	//load login page
	@GetMapping("/")
	public String loginPage() {
		return "login";
	}
	
	//load registration page
	@GetMapping("/register")
	public String registerPage(Model model) {
		model.addAttribute("emp", new Emp());
		return "register";
	}
	
	//save registration data
	@PostMapping("/register")
	public String registerEmp(@ModelAttribute Emp e) {
		service.register(e);
		return "redirect:/";
	}
	
	//login logic
	@PostMapping("/login")
	public String loginEmp(@RequestParam String email,
			@RequestParam String password, 
			HttpSession session, 
			Model model) {
		//validate user from db
		Emp e = service.login(email, password);
		if(e != null) {
			session.setAttribute("empLogged", e);
			return "redirect:/dashboard";
		} else {
			//login failed
			model.addAttribute("error","invalid email or password");
			return "login";
		}
	}
	
	//dashboard
	@GetMapping("/dashboard")
	public String dashboard(HttpSession session, Model model) {
		Emp e = (Emp)session.getAttribute("empLogged");
		if(e == null) {
			return "redirect:/";
		} 
		model.addAttribute("emp",e);
		return "dashboard";
	}
	
	//logout
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
}
