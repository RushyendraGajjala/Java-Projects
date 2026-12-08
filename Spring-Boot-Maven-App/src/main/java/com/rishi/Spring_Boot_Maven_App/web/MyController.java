package com.rishi.Spring_Boot_Maven_App.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.rishi.Spring_Boot_Maven_App.Service.IGreetingService;

@Controller
public class MyController {
	@Autowired
	private IGreetingService service;
	
//	@RequestMapping(value="/greet", method=RequestMethod.GET)
	@GetMapping("/greeting")
	public String generateWish1(Model model) {
		String res = service.generateGreeting();
		model.addAttribute("wish", res);
		
		return "greet";
	}
	
}