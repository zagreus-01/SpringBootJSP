package SpringBootJSP.controller;

import SpringBootJSP.Services.CategoryService;
import SpringBootJSP.Services.VideoService;
import SpringBootJSP.entity.Category;
import SpringBootJSP.entity.Video;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private VideoService videoService;

    @GetMapping("/")
    public String index() {
        return "redirect:/home"; // ✅ tránh vòng lặp
    }

    @GetMapping("/home")
    public String home(Model model) {
        // Lấy tất cả Category (chỉ Active)
        List<Category> categories = categoryService.findAll()
                .stream()
                .filter(Category::isStatus)
                .toList();

        // Lấy tất cả Video (chỉ Active)
        List<Video> videos = videoService.findAll()
                .stream()
                .filter(Video::isStatus)
                .toList();

        model.addAttribute("categories", categories);
        model.addAttribute("videos", videos);

        return "web/home"; // ✅ JSP ở /WEB-INF/jsp/web/home.jsp
    }
}
