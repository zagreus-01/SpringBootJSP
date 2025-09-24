package SpringBootJSP.controller.manager;

import SpringBootJSP.Services.CategoryService;
import SpringBootJSP.entity.Category;
import SpringBootJSP.entity.Users;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/manager")
public class ManagerHomeController {

	@Autowired
	private CategoryService categoryService; // ✅ Inject service

	@GetMapping("/home")
	public String listCategories(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size,
			HttpSession session, Model model) {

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
}
