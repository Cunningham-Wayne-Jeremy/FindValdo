package com.find.valdo.jeremy.cunningham.FindValdo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.ModelAndView;

@Controller // This is a bean
public class HomeController {
    @GetMapping("/home")
    public ModelAndView home() {
        ModelAndView mav = new ModelAndView("home"); // logical view name
        mav.addObject("message", "Hello, Spring MVC!");
        return mav;

    }
}




