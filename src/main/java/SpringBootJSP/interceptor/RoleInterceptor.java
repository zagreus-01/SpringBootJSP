package SpringBootJSP.interceptor;

import SpringBootJSP.entity.Users;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            return true; // 🔹 để AuthInterceptor xử lý
        }

        Users user = (Users) session.getAttribute("user");
        String path = request.getServletPath();
        int role = user.getRole();

        // ✅ Role mapping
        if (path.startsWith("/admin/") && role == 2) return true;
        if (path.startsWith("/manager/") && role == 1) return true;
        if (path.startsWith("/user/") && role == 0) return true;

        // ❌ Sai role → về home
        response.sendRedirect(request.getContextPath() + "/home");
        return false;
    }
}
