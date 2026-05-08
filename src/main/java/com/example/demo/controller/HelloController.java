package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloController {

    @GetMapping({"/hello", "/hello/{name}"})
    public String hello(@PathVariable(name="name", required=false) String pathName, 
                        @RequestParam(name="name", required=false) String paramName, 
                        Model model) {
        String name = pathName != null ? pathName : (paramName != null ? paramName : "World");
        model.addAttribute("name", name);
        return "hello";
    }
}
