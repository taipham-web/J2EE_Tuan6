package webbanhang.webbanhang.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import webbanhang.webbanhang.controller.AuthController;
import webbanhang.webbanhang.entity.Role;

@Component
public class AdminAuthorizationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/auth/login?accessDenied=1");
            return false;
        }

        Object role = session.getAttribute(AuthController.SESSION_USER_ROLE);
        if (role == null || !Role.ROLE_ADMIN.equalsIgnoreCase(role.toString())) {
            response.sendRedirect(request.getContextPath() + "/auth/login?accessDenied=1");
            return false;
        }

        return true;
    }
}
