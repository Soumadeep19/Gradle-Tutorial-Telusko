package com.telusko.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeluskoController 
{
		@GetMapping("/")
		public String getInfo() 
		{
			return "Telusko Gradle Application";
		}
}
