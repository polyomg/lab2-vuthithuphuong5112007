package com.poly.l3slide1.Lab2.l2b3product;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// http://localhost:8080/product/form
@Controller
public class ProductController {
    @GetMapping("/product/form")
    public String form() {
        return "Lab2html/l2b3form";
    }

    @PostMapping("/product/save")
    public String save(@ModelAttribute Product product, Model model) {
        // đưa dữ liệu product vào model để hiển thị ở view
        model.addAttribute("product", product);
        return "Lab2html/l2b3form";
    }
}
