package vn.iostar.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class HomeController {
    @GetMapping("/")
    public String index() {
        return "index"; // Spring Boot + Thymeleaf sẽ load index.html trong templates
    }
}
