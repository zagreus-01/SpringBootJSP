package SpringBootJSP.Repository;

import SpringBootJSP.entity.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer> {

    // Tìm user theo username (phục vụ login)
    Optional<Users> findByUsername(String username);

    // Lấy danh sách user theo role + phân trang
    Page<Users> findByRole(int role, Pageable pageable);

    // Lọc user theo trạng thái (active/inactive) + phân trang
    Page<Users> findByStatus(boolean status, Pageable pageable);
}
