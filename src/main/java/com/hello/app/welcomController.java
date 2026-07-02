package com.hello.app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomController {
	@GetMapping("/hello")
	private String HelloWord() {
		return "Welcom to Hello world to world";
	}
	@GetMapping("/version")
	private String getversion() {
		return "name:will apeera";
	}

}
