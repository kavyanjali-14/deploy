package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;

public class csecontroller {
	@GetMapping("/cseacet")
    public String rocks() {
        return "Welcome to jenkins aws";
    }

    @GetMapping("/cse")
    public String rocks1() {
        return "Welcome to third cse";
    }

}
