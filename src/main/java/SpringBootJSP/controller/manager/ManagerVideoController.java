package SpringBootJSP.controller.manager;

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
@RequestMapping("/manager/video")
public class ManagerVideoController {

    @Autowired
    private VideoService videoService;

    private static final String UPLOAD_DIR = "D:\\Ki1_Nam3\\ltWeb\\VideoUploads";

    // ✅ Khi vào /manager/video → tự động chuyển sang /manager/video/list
    @GetMapping("")
    public String redirectToList() {
        return "redirect:/manager/video/list";
    }

    // ✅ Danh sách video theo manager (có phân trang)
    @GetMapping("/list")
    public String listVideos(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "5") int size,
                             @RequestParam(required = false) String keyword,
                             HttpSession session,
                             Model model) {

        Users manager = (Users) session.getAttribute("user");
        if (manager == null) return "redirect:/login";

        Page<Video> videoPage;

        if (keyword != null && !keyword.isEmpty()) {
            videoPage = videoService.searchByTitle(keyword, page, size);
            model.addAttribute("keyword", keyword);
        } else {
            videoPage = videoService.findByUserId(manager.getId(), page, size);
        }

        model.addAttribute("videos", videoPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", videoPage.getTotalPages() > 0 ? videoPage.getTotalPages() : 1);

        return "manager/videolist"; // JSP: /WEB-INF/views/manager/videolist.jsp
    }

    // ✅ Save (Add/Edit chung)
    @PostMapping("/save")
    public String saveVideo(@RequestParam(required = false) Integer id,
                            @RequestParam String title,
                            @RequestParam(defaultValue = "false") boolean status,
                            @RequestParam("file") MultipartFile file,
                            HttpSession session) throws IOException {

        Users manager = (Users) session.getAttribute("user");
        if (manager == null) return "redirect:/login";

        Video v = (id != null)
                ? videoService.findById(id).orElse(new Video())
                : new Video();

        v.setTitle(title);
        v.setStatus(status);

        // Upload file mới (nếu có)
        if (!file.isEmpty()) {
            new File(UPLOAD_DIR).mkdirs();
            String fileName = file.getOriginalFilename();
            file.transferTo(new File(UPLOAD_DIR, fileName));
            v.setUrl(fileName);
        }

        v.setUser(manager);
        videoService.save(v);

        return "redirect:/manager/video/list";
    }

    // ✅ Delete (chỉ cho phép xóa video của chính manager)
    @GetMapping("/delete")
    public String deleteVideo(@RequestParam int id, HttpSession session) {
        Users manager = (Users) session.getAttribute("user");
        if (manager == null) return "redirect:/login";

        videoService.findById(id).ifPresent(v -> {
            if (v.getUser().getId() == manager.getId()) {
                videoService.deleteById(id);
            }
        });

        return "redirect:/manager/video/list";
    }
}
