package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.project.entity.Employee;
import com.project.service.EmployeeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class EmployeeController {
	@Autowired
	private EmployeeService service;

	@RequestMapping("")
	public ModelAndView welcome() {
		return new ModelAndView("index.jsp");
	}

	@RequestMapping("saveuser")
	public ModelAndView saveEmployee(@ModelAttribute Employee employee) {
		Employee result = service.saveEmployee(employee);
		if (result != null) {
			ModelAndView mv = new ModelAndView("register.jsp");
			mv.addObject("status", "Employee Added Successfully....");
			return mv;
		} else {
			ModelAndView mv = new ModelAndView("register.jsp");
			mv.addObject("status", "Employee Not Added....");
			return mv;
		}
	}

	@RequestMapping("login")
	public ModelAndView login(@RequestParam String email, @RequestParam String password, HttpSession session) {
		if (email.equals("manager@codegnan.com") && password.equals("manager@cg")) {
			session.setAttribute("email", email);
			ModelAndView mv = new ModelAndView("manager.jsp");
			return mv;
		} else {
			long count = service.checkLogin(email, password);
			if (count != 0) {
				session.setAttribute("email", email);
				ModelAndView mv = new ModelAndView("employee.jsp");
				return mv;
			} else {
				ModelAndView mv = new ModelAndView("login.jsp");
				mv.addObject("status", "Login Failed...");
				return mv;
			}

		}
	}

	@RequestMapping("view")
	public ModelAndView viewProfile(HttpSession session) {
		String email = (String) session.getAttribute("email");
		Employee employee = service.getProfile(email);
		if (employee.getId() != 0) {
			ModelAndView mv = new ModelAndView("viewprofile.jsp");
			mv.addObject("employee", employee);
			return mv;
		} else {
			ModelAndView mv = new ModelAndView("viewprofile.jsp");
			mv.addObject("status", "Employee not found...");
			return mv;
		}
	}

	@RequestMapping("logout")
	public ModelAndView logout(HttpSession session) {
		session.invalidate();
		ModelAndView mv = new ModelAndView("login.jsp");
		return mv;
	}

	@RequestMapping("findAll")
	public ModelAndView getAllEmployees() {
		List<Employee> empList = service.findAll();
		ModelAndView mv = new ModelAndView("viewemps.jsp");
		mv.addObject("empList", empList);
		return mv;
	}

	@RequestMapping("search")
	public ModelAndView searchEmployee(@RequestParam int id) {
		Employee employee = service.findById(id);
		if (employee.getId() != 0) {
			ModelAndView mv = new ModelAndView("viewemp.jsp");
			mv.addObject("employee", employee);
			return mv;
		} else {
			ModelAndView mv = new ModelAndView("search.jsp");
			mv.addObject("status", "Employee not found...");
			return mv;
		}
	}

	@RequestMapping("edituser")
	public ModelAndView editEmployee(@ModelAttribute Employee employee) {
		Employee res = service.findById(employee.getId());
		employee.setPassword(res.getPassword());
		Employee result = service.saveEmployee(employee);
		if (result != null) {
			ModelAndView mv = new ModelAndView("findAll");
			return mv;
		} else {
			ModelAndView mv = new ModelAndView("edit.jsp");
			mv.addObject("status", "Employee Not updated....");
			return mv;
		}
	}

	@RequestMapping("delete")
	public ModelAndView deleteEmployee(@RequestParam int id) {
		service.deleteById(id);
		ModelAndView mv = new ModelAndView("findAll");
		return mv;

	}
}
