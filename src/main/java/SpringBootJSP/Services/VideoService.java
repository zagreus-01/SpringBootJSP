package SpringBootJSP.Services;

import SpringBootJSP.entity.Video;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface VideoService {

    // Lấy tất cả video (không phân trang)
    List<Video> findAll();

    // Lấy tất cả video có phân trang
    Page<Video> findAll(int page, int size);

    // Tìm video theo id
    Optional<Video> findById(int id);

    // Tìm video theo tiêu đề (có phân trang)
    Page<Video> searchByTitle(String keyword, int page, int size);

    // Lấy video theo trạng thái (active/inactive)
    Page<Video> findByStatus(boolean status, int page, int size);

    // Lấy video theo userId
    Page<Video> findByUserId(int userId, int page, int size);

    // Lưu hoặc cập nhật video
    Video save(Video video);

    // Xóa video theo id
    void deleteById(int id);
}
