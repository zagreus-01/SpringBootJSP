package SpringBootJSP.controller;

import SpringBootJSP.Services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private UsersService usersService;

    // Hiển thị form login
    @GetMapping("/login")
    public String showLoginForm() {
        return "web/login"; // JSP: /WEB-INF/views/web/login.jsp
    }

    // Xử lý login
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        return usersService.findByUsername(username)
                .filter(user -> user.getPassword().equals(password))
                .map(user -> {
                    session.setAttribute("user", user);

                    // Điều hướng theo role
                    switch (user.getRole()) {
                        case 0: return "redirect:/user/home";
                        case 1: return "redirect:/manager/home";
                        case 2: return "redirect:/admin/home";
                        default: return "redirect:/";
                    }
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Sai username hoặc password");
                    return "web/login"; // ✅ sửa ở đây cho thống nhất
                });
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
