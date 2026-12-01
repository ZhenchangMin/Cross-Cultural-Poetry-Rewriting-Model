package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping({"/about", "/changelog", "/disclaimer"})
    public String showPage() {
        return "forward:/index.html";
    }
}
