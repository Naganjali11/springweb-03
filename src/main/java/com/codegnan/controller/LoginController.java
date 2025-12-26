package com.codegnan.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LoginController {
	@RequestMapping("/checklogin")
public String doCheck(HttpServletRequest request) {
	String email=request.getParameter("email");
	String password=request.getParameter("password");
	if(email.equals("codegnan@gmail")&&password.equals("codegnan")) {
		return"success";
	}
	return "failure";
	
	}
}
