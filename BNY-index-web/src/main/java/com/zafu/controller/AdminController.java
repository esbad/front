package com.zafu.controller;

import com.zafu.pojo.dto.ChangeRoleDTO;
import com.zafu.pojo.Result;
import com.zafu.service.UserService;
import com.zafu.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/change-role")
    public Result<String> changeUserRole(@RequestBody ChangeRoleDTO dto, HttpServletRequest request) {
        // 1. 从 Token 中获取当前操作者的 ID
        String token = request.getHeader("Authorization");
        Claims claims = jwtUtils.getClaimsByToken(token);
        Long currentUserId = Long.valueOf(claims.get("userId").toString());

        try {
            // 2. 调用 Service 执行修改
            userService.updateUserRole(currentUserId, dto);
            return Result.success("角色修改成功", null);
        } catch (RuntimeException e) {
            return Result.error(403, e.getMessage());
        }
    }
}