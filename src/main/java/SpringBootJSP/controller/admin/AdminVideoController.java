package SpringBootJSP.controller.admin;

import SpringBootJSP.Services.VideoService;
import SpringBootJSP.entity.Users;
import SpringBootJSP.entity.Video;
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
@RequestMapping("/admin/video")
public class AdminVideoController {

    @Autowired
    private VideoService videoService;

    private static final String UPLOAD_DIR = "D:\\Ki1_Nam3\\ltWeb\\VideoUploads";

    // ✅ Khi vào /admin/video → redirect sang /list
    @GetMapping("")
    public String redirectToList() {
        return "redirect:/admin/video/list";
    }

    // ✅ Danh sách video (có tìm kiếm + phân trang)
    @GetMapping("/list")
    public String listVideos(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "5") int size,
                             @RequestParam(required = false) String keyword,
                             Model model) {

        Page<Video> videoPage;

        if (keyword != null && !keyword.isEmpty()) {
            videoPage = videoService.searchByTitle(keyword, page, size);
            model.addAttribute("keyword", keyword);
        } else {
            videoPage = videoService.findAll(page, size);
        }

        model.addAttribute("videos", videoPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", videoPage.getTotalPages() > 0 ? videoPage.getTotalPages() : 1);

        return "admin/videolist"; // JSP
    }

    // ✅ Save (thêm + sửa)
    @PostMapping("/save")
    public String saveVideo(@RequestParam(required = false) Integer id,
                            @RequestParam String title,
                            @RequestParam(defaultValue = "false") boolean status,
                            @RequestParam("file") MultipartFile file,
                            HttpSession session) throws IOException {

        Users admin = (Users) session.getAttribute("user");
        if (admin == null) return "redirect:/login";

        Video v = (id != null)
                ? videoService.findById(id).orElse(new Video())
                : new Video();

        v.setTitle(title);
        v.setStatus(status);

        // upload file
        if (!file.isEmpty()) {
            new File(UPLOAD_DIR).mkdirs();
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            file.transferTo(new File(UPLOAD_DIR, fileName));
            v.setUrl(fileName);
        }

        v.setUser(admin);
        videoService.save(v);

        return "redirect:/admin/video/list";
    }

    // ✅ Delete
    @GetMapping("/delete")
    public String deleteVideo(@RequestParam int id) {
        videoService.deleteById(id);
        return "redirect:/admin/video/list";
    }
}
