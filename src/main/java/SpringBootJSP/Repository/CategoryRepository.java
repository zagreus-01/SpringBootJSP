package SpringBootJSP.Repository;

import SpringBootJSP.entity.Category;
import SpringBootJSP.entity.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    // Search theo tên
    Page<Category> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

    // ✅ Tìm category theo đối tượng User
    List<Category> findByUser(Users user);

    // ✅ Tìm category theo User có phân trang
    Page<Category> findByUser(Users user, Pageable pageable);
}
