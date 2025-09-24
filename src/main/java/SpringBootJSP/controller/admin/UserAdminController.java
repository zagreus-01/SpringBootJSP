package SpringBootJSP.controller.admin;

import SpringBootJSP.Services.UsersService;
import SpringBootJSP.entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/user")
public class UserAdminController {

    @Autowired
    private UsersService usersService;

    // ✅ List user
    @GetMapping("/list")
    public String listUsers(@RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "5") int size,
                            @RequestParam(required = false) String keyword,
                            Model model) {

        Page<Users> userPage;

        if (keyword != null && !keyword.isEmpty()) {
            // Nếu bạn muốn tìm theo username/email/phone thì viết repo riêng
            // ở đây demo search theo username
            userPage = usersService.findAll(page, size) // fallback
                    .map(u -> u) ; // Tạm (sẽ refine thêm)
            model.addAttribute("keyword", keyword);
        } else {
            userPage = usersService.findAll(page, size);
        }

        model.addAttribute("users", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPages());

        return "admin/listUser"; // ✅ view JSP
    }

    // ✅ Save (add/edit)
    @PostMapping("/save")
    public String saveUser(@RequestParam(required = false) Integer id,
                           @RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String fullname,
                           @RequestParam String email,
                           @RequestParam String phone,
                           @RequestParam int role,
                           @RequestParam(defaultValue = "false") boolean status) {

        Users u = (id != null)
                ? usersService.findById(id).orElse(new Users())
                : new Users();

        u.setUsername(username);
        u.setPassword(password);
        u.setFullname(fullname);
        u.setEmail(email);
        u.setPhone(phone);
        u.setRole(role);
        u.setStatus(status);

        usersService.save(u);

        return "redirect:/admin/user/list";
    }

    // ✅ Delete
    @GetMapping("/delete")
    public String deleteUser(@RequestParam int id) {
        usersService.deleteById(id);
        return "redirect:/admin/user/list";
    }
}
