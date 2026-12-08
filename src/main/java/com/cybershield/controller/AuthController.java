package com.cybershield.controller;

import com.cybershield.model.AppUser;
import com.cybershield.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/** Handles sign-in, account creation and sign-out requests. */
@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping({"/", "/login"})
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String signIn(@RequestParam String email,
                         @RequestParam String password,
                         HttpSession session,
                         Model model) {
        AppUser user = authService.authenticate(email, password);

        if (user == null) {
            model.addAttribute("error", "Invalid email or password.");
            return "login";
        }

        session.setAttribute("loggedInUser", user);
        session.setAttribute("userName", user.getFullName());
        session.setAttribute("userRole", user.getRole());
        return "redirect:/dashboard";
    }

    @GetMapping("/register")
    public String showRegistrationPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String fullName,
                           @RequestParam String email,
                           @RequestParam String password,
                           Model model) {
        String registrationError = authService.register(fullName, email, password);

        if (registrationError != null) {
            model.addAttribute("error", registrationError);
            return "register";
        }

        model.addAttribute("success", "Account created. You can now sign in.");
        return "login";
    }

    @GetMapping("/logout")
    public String signOut(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
