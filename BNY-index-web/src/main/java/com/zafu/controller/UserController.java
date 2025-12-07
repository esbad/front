package com.zafu.controller;

import com.zafu.pojo.dto.LoginDTO;
import com.zafu.pojo.dto.RegisterDTO;
import com.zafu.pojo.Result;
import com.zafu.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/user")
// @CrossOrigin // 如果前后端分离且跨域，可能需要加这个注解
public class UserController {

    @Autowired
    private UserService userService;



    /**
     * 注册接口
     * 请求路径: POST /user/register
     */
    @PostMapping("/register")
    public Result<String> register(@RequestBody RegisterDTO registerDTO) {
        log.info("收到注册请求，用户名: {}", registerDTO.getUsername());

        try {
            // 1. 调用 Service 层的注册逻辑
            userService.register(registerDTO);

            // 2. 如果没报错，返回成功
            return Result.success("注册成功", null);

        } catch (RuntimeException e) {
            // 3. 如果报错（比如用户名已存在），返回错误信息
            log.error("注册失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }

    /**
     * 登录接口
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginDTO loginDTO) {
        log.info("用户登录请求: {}", loginDTO.getUsername());

        try {
            // 调用 Service 逻辑
            Map<String, Object> loginData = userService.login(
                    loginDTO.getUsername(),
                    loginDTO.getPassword()
            );
            return Result.success("登录成功", loginData);

        } catch (RuntimeException e) {
            log.error("登录失败: {}", e.getMessage());
            // 捕获 Service 抛出的异常，返回错误信息
            return Result.error(e.getMessage());
        }
    }
}