package com.find.valdo.jeremy.cunningham.FindValdo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class GenerateController {
    @GetMapping("/generate")
    public ModelAndView generate() {
        ModelAndView mav = new ModelAndView("generate"); // logical view name
        mav.addObject("message", "Lets generate some messages!");
        return mav;

    }
}
