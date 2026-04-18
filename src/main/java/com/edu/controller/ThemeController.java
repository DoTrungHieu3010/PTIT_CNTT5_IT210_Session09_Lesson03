package com.edu.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ThemeController {
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
        if (!"dark".equals(theme) && !"light".equals(theme)) {
            theme = "light";
        }
        Cookie cookie = new Cookie("theme", theme);
        cookie.setMaxAge(60 * 60 * 24 * 30);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        response.addCookie(cookie);
        return "redirect:/";
    }

    @GetMapping("/")
    public String home(HttpServletRequest request, Model model) {
        String theme = "light";
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("theme".equals(c.getName())) {
                    String value = c.getValue();
                    if ("dark".equals(value) || "light".equals(value)) {
                        theme = value;
                    }
                    break;
                }
            }
        }

        model.addAttribute("theme", theme);
        return "home";
    }
}