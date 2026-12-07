package com.cybershield.controller;

import com.cybershield.model.AppUser;
import com.cybershield.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final AuthService auth;
    public AuthController(AuthService auth){this.auth=auth;}

    @GetMapping({"/","/login"}) public String loginPage() { return "login"; }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password,
                        HttpSession session, Model model) {
        AppUser user=auth.authenticate(email,password);
        if(user==null){model.addAttribute("error","Invalid email or password."); return "login";}
        session.setAttribute("loggedInUser",user);
        session.setAttribute("userName",user.getFullName());
        session.setAttribute("userRole",user.getRole());
        return "redirect:/dashboard";
    }

    @GetMapping("/register") public String registerPage(){return "register";}
    @PostMapping("/register")
    public String register(@RequestParam String fullName, @RequestParam String email,
                           @RequestParam String password, Model model) {
        String error=auth.register(fullName,email,password);
        if(error!=null){model.addAttribute("error",error); return "register";}
        model.addAttribute("success","Account created. You can now sign in.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session){session.invalidate(); return "redirect:/login";}
}
