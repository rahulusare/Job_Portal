package com.jobportal.config;

import com.jobportal.entity.User;
import jakarta.servlet.http.*;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

/** Role-based access control based on the HTTP session. */
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod method)) return true;
        boolean api = req.getRequestURI().startsWith(req.getContextPath() + "/api/");
        String action = method.getMethod().getName();
        if (api && action.equals("search")) return true;

        User.Role needed = api
            ? (action.equals("apply") ? User.Role.SEEKER : User.Role.POSTER)
            : (method.getBeanType().getSimpleName().startsWith("Poster") ? User.Role.POSTER : User.Role.SEEKER);
        HttpSession session = req.getSession(false);
        Object role = session == null ? null : session.getAttribute("role");
        if (role == needed) return true;

        if (api) res.sendError(role == null ? 401 : 403);
        else res.sendRedirect(req.getContextPath() + "/login");
        return false;
    }
}
