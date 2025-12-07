package com.djibril.SpringSecEx.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelleController {
	
	@GetMapping("/")
	public String hello() {
		return "Hello, World!";
	}

}
