package com.find.valdo.jeremy.cunningham.FindValdo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class AboutController {
    @GetMapping("/about")
    public ModelAndView about() {
        ModelAndView mav = new ModelAndView("about"); // logical view name
        mav.addObject("message", "About us!");
        return mav;

    }
}