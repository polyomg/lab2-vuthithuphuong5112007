package com.poly.l3slide1.Lab2.l2b3product;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// http://localhost:8080/l2b3product/l2b3form
@Controller
public class ProductController1 {
    @GetMapping("/l2b3product/l2b3form")
    public String form() {
        return "Lab2html/l2b3form";
    }

    @PostMapping("/l2b3product/l2b3save")
    public String save(@ModelAttribute Product1 product, Model model) {
        // đưa dữ liệu product vào model để hiển thị ở view
        model.addAttribute("product", product);
        return "Lab2html/l2b3form";
    }
}
