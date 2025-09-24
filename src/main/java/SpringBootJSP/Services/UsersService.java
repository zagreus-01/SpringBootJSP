package SpringBootJSP.Services;

import SpringBootJSP.entity.Users;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface UsersService {

    // Lấy tất cả user (không phân trang)
    List<Users> findAll();

    // Lấy user có phân trang
    Page<Users> findAll(int page, int size);

    // Tìm user theo id
    Optional<Users> findById(int id);

    // Tìm user theo username (phục vụ login)
    Optional<Users> findByUsername(String username);

    // Lấy user theo role (có phân trang)
    Page<Users> findByRole(int role, int page, int size);

    // Lấy user theo status (có phân trang)
    Page<Users> findByStatus(boolean status, int page, int size);

    // Thêm / cập nhật user
    Users save(Users user);

    // Xóa user theo id
    void deleteById(int id);
}
