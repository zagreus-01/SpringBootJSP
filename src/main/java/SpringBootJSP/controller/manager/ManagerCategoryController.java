package SpringBootJSP.controller.manager;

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
@RequestMapping("/manager/category")
public class ManagerCategoryController {

    @Autowired
    private CategoryService categoryService;

    private static final String UPLOAD_DIR = "D:\\Ki1_Nam3\\ltWeb\\Anh_btth";

    // ✅ List category theo User đang login (có phân trang)
    @GetMapping("/list")
    public String listCategories(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "5") int size,
                                 HttpSession session,
                                 Model model) {

        Users manager = (Users) session.getAttribute("user");
        if (manager == null) {
            return "redirect:/login";
        }

        Page<Category> categoryPage = categoryService.findByUser(manager, page, size);

        model.addAttribute("categories", categoryPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", categoryPage.getTotalPages());

        return "manager/home"; // JSP
    }

    // ✅ Save (Add/Edit chung)
    @PostMapping("/save")
    public String saveCategory(@RequestParam(required = false) Integer id,
                               @RequestParam String name,
                               @RequestParam(defaultValue = "false") boolean status,
                               @RequestParam("imgFile") MultipartFile file,
                               HttpSession session) throws IOException {

        Users manager = (Users) session.getAttribute("user");
        if (manager == null) {
            return "redirect:/login";
        }

        Category c = (id != null)
                ? categoryService.findById(id).orElse(new Category())
                : new Category();

        c.setName(name);
        c.setStatus(status);

        // Upload ảnh mới nếu có
        if (!file.isEmpty()) {
            new File(UPLOAD_DIR).mkdirs();
            file.transferTo(new File(UPLOAD_DIR, file.getOriginalFilename()));
            c.setImg(file.getOriginalFilename());
        }

        c.setUser(manager);
        categoryService.save(c);

        return "redirect:/manager/category/list";
    }

    // ✅ Delete
    @GetMapping("/delete")
    public String deleteCategory(@RequestParam int id, HttpSession session) {
        Users manager = (Users) session.getAttribute("user");
        if (manager == null) {
            return "redirect:/login";
        }

        categoryService.deleteById(id);
        return "redirect:/manager/category/list";
    }
}
