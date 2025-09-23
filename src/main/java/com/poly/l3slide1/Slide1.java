package com.poly.l3slide1;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

// http://localhost:8080/poly/hello
@Controller
public class Slide1 {
    @RequestMapping("/poly/hello")
    public String sayHello(Model model){
        model.addAttribute("title", "FPT Polytechlic");
        model.addAttribute("subject", "TP00328-VuThiThuPhuong");
        return "hello";
    }
}
