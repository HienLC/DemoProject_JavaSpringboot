package com.example.demo.controller;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String showCustomerLoginPage() {
        return "login-customer";
    }

    @PostMapping("/login")
    public String handleCustomerLogin(
            @RequestParam("account") String account,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {

        User user = userService.login(account, password);

        if (user != null && "CUSTOMERS".equals(user.getRole())) {
            session.setAttribute("loggedInUser", user);
            return "redirect:/index";
        }
        model.addAttribute("error", "Tài khoản hoặc mật khẩu không đúng");
        return "login-customer";
    }

    @GetMapping("/admin/login")
    public String showAdminLoginPage() {
        return "login-admin";
    }

    @PostMapping("/admin/login")
    public String handleAdminLogin(
            @RequestParam("account") String account,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {

        User user = userService.login(account, password);
        
        if (user != null && "ADMIN".equals(user.getRole())) {
            session.setAttribute("loggedInUser", user);
            return "redirect:/index";
        }
        model.addAttribute("error", "Tài khoản hoặc mật khẩu không đúng");
        return "login-admin";
    }

    @GetMapping("/index")
    public String showIndexPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("fullName", user.getFullName());

        return "index";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}