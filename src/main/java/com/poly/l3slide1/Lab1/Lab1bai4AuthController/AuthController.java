package com.poly.l3slide1.Lab1.Lab1bai4AuthController;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// http://localhost:8080/l1b4login/l1b4form
@Controller
@RequestMapping("/l1b4login")
public class AuthController {

    @Autowired
    HttpServletRequest request;

    // Hiển thị form
    @GetMapping("/l1b4form")
    public String form() {
        return "/Lab1html/Demol1b4/trangchu"; // trả về login.html
    }

    // Xử lý login
    @PostMapping("/l1b4check")
    public String login(Model model) {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("poly".equals(username) && "123".equals(password)) {
            model.addAttribute("message", "Đăng nhập thành công!");
        } else {
            model.addAttribute("message", "Đăng nhập thất bại!");
        }

        return "/Lab1html/Demol1b4/trangchu"; // quay lại trang login.html
    }
}
