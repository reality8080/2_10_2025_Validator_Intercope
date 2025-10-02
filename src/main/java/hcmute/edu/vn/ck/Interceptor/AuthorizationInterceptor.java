package hcmute.edu.vn.ck.Interceptor;

import hcmute.edu.vn.ck.Entity.Security.CustomUserDetails;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        String method = request.getMethod();

        // Bỏ qua cho login và register (POST /api/users)
        if (uri.equals("/api/users/login") || (uri.equals("/api/users") && method.equals("POST"))) {
            return true;
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        String role = auth.getAuthorities().iterator().next().getAuthority();  // ROLE_CUSTOMER, ROLE_ADMIN, etc.
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        String currentUserId = userDetails.getUser().getUserId();

        String[] uriParts = uri.split("/");
        if (uriParts.length >= 4) {  // /api/users/{id} hoặc /api/users/{id}/profile
            String userId = uriParts[3];

            boolean isProfile = (uriParts.length == 5 && uriParts[4].equals("profile"));

            if (isProfile) {
                // Profile endpoints
                if (method.equals("GET") || method.equals("POST")) {
                    if (role.equals("ROLE_CUSTOMER") && !userId.equals(currentUserId)) {
                        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                        return false;
                    }
                    // ADMIN/STAFF có thể làm tất
                }
            } else {
                // User endpoints /api/users/{id}
                if (method.equals("GET")) {
                    if (role.equals("ROLE_CUSTOMER") && !userId.equals(currentUserId)) {
                        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                        return false;
                    }
                } else if (method.equals("PUT") || method.equals("DELETE")) {
                    if (!role.equals("ROLE_ADMIN") && !role.equals("ROLE_STAFF")) {
                        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                        return false;
                    }
                }
            }
        } else if (uri.equals("/api/users") && method.equals("GET")) {
            // GET all users
            if (!role.equals("ROLE_ADMIN") && !role.equals("ROLE_STAFF")) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                return false;
            }
        }

        return true;
    }
}