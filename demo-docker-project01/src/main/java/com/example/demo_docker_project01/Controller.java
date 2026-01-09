package com.example.demo_docker_project01;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcome")
public class Controller {
    @GetMapping
    public String welcome() {
        return "welcome to docker ";

    }
}
