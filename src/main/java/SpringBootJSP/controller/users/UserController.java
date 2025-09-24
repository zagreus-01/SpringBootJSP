package SpringBootJSP.controller.users;

import SpringBootJSP.Services.CategoryService;
import SpringBootJSP.Services.VideoService;
import SpringBootJSP.entity.Category;
import SpringBootJSP.entity.Video;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private VideoService videoService;

    // ✅ Trang chủ: hiển thị tất cả category
    @GetMapping({"/home", "/category"})
    public String listCategories(Model model) {
        List<Category> list = categoryService.findAll();
        model.addAttribute("categories", list);
        return "web/home"; // gọi JSP: /WEB-INF/jsp/web/home.jsp
    }

    // ✅ Trang video: chỉ hiển thị video đang active
    @GetMapping("/video")
    public String listVideos(Model model) {
        List<Video> list = videoService.findAll()
                .stream()
                .filter(Video::isStatus) // lọc video active
                .toList();
        model.addAttribute("videos", list);
        return "web/videolist"; // gọi JSP: /WEB-INF/jsp/web/videolist.jsp
    }
}
