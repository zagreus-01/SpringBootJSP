package SpringBootJSP.Services;

import SpringBootJSP.entity.Category;
import SpringBootJSP.entity.Users;

import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface CategoryService {

    // Lấy tất cả category (không phân trang)
    List<Category> findAll();

    // Lấy category có phân trang
    Page<Category> findAll(int page, int size);

    // Tìm category theo id
    Optional<Category> findById(int id);

    // Tìm category theo tên + phân trang
    Page<Category> searchByName(String keyword, int page, int size);

    // Lưu hoặc cập nhật category
    Category save(Category category);

    // Xóa category theo id
    void deleteById(int id);
    
    List<Category> findByUser(Users user);
    
    Page<Category> findByUser(Users user, int page, int size);

}
