package com.MavenSpringboot.maven;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
	@Autowired
	@RequestMapping("/test")
	public String test() {
		return "Hello World";
	}

}
