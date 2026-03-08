package com.coders.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {
//	@RequestMapping("/hai")
//	@ResponseBody
//	public String hai() {
//
//		return "hai method";
//		
//	}
//	
//	@RequestMapping("/hello")
//	@ResponseBody
//	public String Hello() {
//		return "hello method";
//	}

	@GetMapping("/")
	public String add() {
		return "add ";
	}
	
	@GetMapping("/sub")
	public String sub() {
		return "sub ";
		
	}

}