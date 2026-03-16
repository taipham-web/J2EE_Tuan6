package webbanhang.webbanhang.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;
import webbanhang.webbanhang.entity.Role;
import webbanhang.webbanhang.entity.User;
import webbanhang.webbanhang.service.UserService;

@Controller
@RequestMapping("/auth")
public class AuthController {

    public static final String SESSION_USER_ID = "currentUserId";
    public static final String SESSION_USER_ROLE = "currentUserRole";

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String showLoginPage(@RequestParam(value = "registered", required = false) String registered,
                                @RequestParam(value = "accessDenied", required = false) String accessDenied,
                                @RequestParam(value = "error", required = false) String error,
                                Model model) {
        if (registered != null) {
            model.addAttribute("successMessage", "Dang ky thanh cong. Vui long dang nhap.");
        }
        if (accessDenied != null) {
            model.addAttribute("errorMessage", "Ban can dang nhap bang tai khoan ADMIN de truy cap trang quan tri.");
        }
        if (error != null) {
            model.addAttribute("errorMessage", "Email hoac mat khau khong hop le.");
        }
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("email") String email,
                        @RequestParam("password") String password,
                        HttpSession session,
                        Model model) {
        boolean validInput = email != null && !email.isBlank() && password != null && !password.isBlank();
        if (!validInput) {
            model.addAttribute("errorMessage", "Email hoac mat khau khong hop le.");
            model.addAttribute("email", email);
            return "auth/login";
        }

        User user = userService.authenticate(email, password).orElse(null);
        if (user == null) {
            model.addAttribute("errorMessage", "Email hoac mat khau khong hop le.");
            model.addAttribute("email", email);
            return "auth/login";
        }

        session.setAttribute(SESSION_USER_ID, user.getId());
        String roleName = user.getRole() != null ? user.getRole().getName() : null;
        session.setAttribute(SESSION_USER_ROLE, roleName);
        if (Role.ROLE_ADMIN.equalsIgnoreCase(roleName)) {
            return "redirect:/";
        }
        return "redirect:/shop";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/auth/login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam("fullName") String fullName,
                           @RequestParam("email") String email,
                           @RequestParam("password") String password,
                           @RequestParam("confirmPassword") String confirmPassword,
                           Model model) {
        if (fullName == null || fullName.isBlank() || email == null || email.isBlank()) {
            model.addAttribute("errorMessage", "Vui long nhap day du thong tin.");
            model.addAttribute("fullName", fullName);
            model.addAttribute("email", email);
            return "auth/register";
        }

        if (password == null || password.isBlank() || !password.equals(confirmPassword)) {
            model.addAttribute("errorMessage", "Mat khau xac nhan khong khop.");
            model.addAttribute("fullName", fullName);
            model.addAttribute("email", email);
            return "auth/register";
        }

        if (userService.existsByEmail(email)) {
            model.addAttribute("errorMessage", "Email da ton tai.");
            model.addAttribute("fullName", fullName);
            model.addAttribute("email", email);
            return "auth/register";
        }

        userService.registerUser(fullName.trim(), email.trim().toLowerCase(), password);
        return "redirect:/auth/login?registered=1";
    }
}
