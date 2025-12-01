package com.find.valdo.jeremy.cunningham.FindValdo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class  ImageDb{
    @GetMapping("/images")
    public ModelAndView images() {
        ModelAndView mav = new ModelAndView("images"); // logical view name
        mav.addObject("message", "Here is a list of images that have been generated!");
        return mav;
    }
}
