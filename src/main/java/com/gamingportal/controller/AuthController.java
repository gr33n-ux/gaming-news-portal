package com.gamingportal.controller;

import com.gamingportal.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String confirmPassword,
                               Model model) {

        if (username == null || username.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty() ||
                confirmPassword == null || confirmPassword.trim().isEmpty()) {

            model.addAttribute("error", "Sva polja su obavezna.");
            return "register";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Lozinke se ne podudaraju.");
            return "register";
        }

        if (authService.usernameExists(username.trim())) {
            model.addAttribute("error", "Korisničko ime već postoji.");
            return "register";
        }

        if (authService.emailExists(email.trim())) {
            model.addAttribute("error", "Email već postoji.");
            return "register";
        }

        authService.registerUser(username, email, password);

        return "redirect:/login?registered";
    }
}