package SpringBootJSP.controller.admin;

import SpringBootJSP.Services.CategoryService;
import SpringBootJSP.entity.Category;
import SpringBootJSP.entity.Users;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/admin/category")
public class CategoryAdminController {

    @Autowired
    private CategoryService categoryService;

    private static final String UPLOAD_DIR = "D:\\Ki1_Nam3\\ltWeb\\Anh_btth";

    // ✅ List + phân trang + tìm kiếm
    @GetMapping("/list")
    public String listCategories(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "5") int size,
                                 @RequestParam(required = false) String keyword,
                                 Model model) {

        Page<Category> categoryPage;

        if (keyword != null && !keyword.isEmpty()) {
            categoryPage = categoryService.searchByName(keyword, page, size);
            model.addAttribute("keyword", keyword);
        } else {
            categoryPage = categoryService.findAll(page, size);
        }

        model.addAttribute("categories", categoryPage.getContent());
        model.addAttribute("currentPage", page);

        // fix end < 0 khi không có dữ liệu
        int totalPages = categoryPage.getTotalPages();
        model.addAttribute("totalPages", totalPages > 0 ? totalPages : 1);

        return "admin/home"; // => /WEB-INF/views/admin/home.jsp
    }

    // ✅ Save (Add/Edit chung)
    @PostMapping("/save")
    public String saveCategory(@RequestParam(required = false) Integer id,
                               @RequestParam String name,
                               @RequestParam(required = false, defaultValue = "false") boolean status,
                               @RequestParam("imgFile") MultipartFile file,
                               HttpSession session) throws IOException {

        Users currentAdmin = (Users) session.getAttribute("user");

        Category c = (id != null)
                ? categoryService.findById(id).orElse(new Category())
                : new Category();

        c.setName(name);
        c.setStatus(status);

        // Upload ảnh
        if (!file.isEmpty()) {
            new File(UPLOAD_DIR).mkdirs();
            file.transferTo(new File(UPLOAD_DIR, file.getOriginalFilename()));
            c.setImg(file.getOriginalFilename());
        }

        c.setUser(currentAdmin);
        categoryService.save(c);

        return "redirect:/admin/category/list";
    }

    // ✅ Delete
    @GetMapping("/delete")
    public String deleteCategory(@RequestParam int id) {
        categoryService.deleteById(id);
        return "redirect:/admin/category/list";
    }
}
