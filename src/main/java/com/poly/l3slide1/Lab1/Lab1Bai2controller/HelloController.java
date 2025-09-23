package com.poly.l3slide1.Lab1.Lab1Bai2controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

// http://localhost:8080/poly/helloworld
@Controller
public class HelloController {
    @RequestMapping("/poly/helloworld")
    public String sayHello(Model model){
        model.addAttribute("title", "FPT Polytechlic");
        model.addAttribute("subject",   "Hello World - TP00328 - VuThiThuPhuong");
        return "Lab1html/Demol1b2/helloworld";
    }
}
