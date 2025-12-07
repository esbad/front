package com.zafu.interceptor;

import com.zafu.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 👉 [调试大法] 打印当前请求的路径，看看 WebConfig 到底有没有生效
        String requestURI = request.getRequestURI();
        System.out.println(">>> 拦截器正在检查路径: " + requestURI);

        // 👉 加上这一段：如果是 OPTIONS 请求，直接放行，不校验 Token
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 1. 获取请求头中的令牌 (Token)
        String token = request.getHeader("Authorization");

        // 2. 判断令牌是否存在
        if (!StringUtils.hasLength(token)) {
            response.setStatus(401); // 401 未授权
            return false; // 拦截
        }

        // ---------------------------------------------------------
        // 【核心修复点】: 去除 "Bearer " 前缀
        // ---------------------------------------------------------
        // 前端通常传: "Bearer eyJhbGciOiJIUzI1..."
        // 我们只需要: "eyJhbGciOiJIUzI1..."
        if (token.startsWith("Bearer ")) {
            token = token.substring(7); // 去掉前7个字符 ("Bearer ")
        }

        // 另外，防止前后有意外的空格，做一下 trim()
        token = token.trim();
        // ---
        // 3. 解析令牌
        try {
            Claims claims = jwtUtils.getClaimsByToken(token);
            if (claims == null) {
                // 解析失败（过期或伪造）
                response.setStatus(401);
                return false;
            }

            // 4. (可选) 将用户信息存入 ThreadLocal 或 Request 域，方便后续 Controller 使用
            // request.setAttribute("userId", claims.get("userId"));

            // 5. 放行
            return true;

        } catch (Exception e) {
            response.setStatus(401);
            return false;
        }
    }
}