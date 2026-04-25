package com.example.bai01_ss15.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String redirectToTodos() {
        return "redirect:/todos";
    }
}

