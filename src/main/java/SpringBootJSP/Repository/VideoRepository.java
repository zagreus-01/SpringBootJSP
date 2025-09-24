package SpringBootJSP.Repository;

import SpringBootJSP.entity.Video;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VideoRepository extends JpaRepository<Video, Integer> {

    // Tìm video theo tiêu đề (có phân trang)
    Page<Video> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    // Lấy video theo trạng thái (active/inactive)
    Page<Video> findByStatus(boolean status, Pageable pageable);

    // Lấy video theo userId (ai upload)
    Page<Video> findByUser_Id(int userId, Pageable pageable);
}
