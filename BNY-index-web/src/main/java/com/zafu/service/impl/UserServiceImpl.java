package com.zafu.service.impl;

import com.zafu.mapper.UserMapper;
import com.zafu.mapper.UserRoleMapper;
import com.zafu.pojo.dto.ChangeRoleDTO;
import com.zafu.pojo.dto.RegisterDTO;
import com.zafu.pojo.User;
import com.zafu.service.UserService;
import com.zafu.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    // 注入修改后的 JwtUtils 组件
    @Autowired
    private JwtUtils jwtUtils;

    // [新增] 注入用户角色关联 Mapper
    @Autowired
    private UserRoleMapper userRoleMapper;

    @Override
    public Map<String, Object> login(String username, String password) {
        // 1. 根据用户名从数据库查询用户
        User user = userMapper.findByUsername(username);

        // 2. 检查用户是否存在
        if (user == null) {
            throw new RuntimeException("用户名不存在");
        }

        // 3. 比对密码
        // ⚠️ 生产环境建议使用 BCryptPasswordEncoder 进行加密比对
        if (!user.getPasswordHash().equals(password)) {
            throw new RuntimeException("密码错误");
        }

        // 4. 登录成功，准备 Token 载荷
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getUserId());
        claims.put("username", user.getUsername());

        // 使用注入的 jwtUtils 生成 Token (非静态方法)
        String token = jwtUtils.generateToken(claims);

        // 5. 更新最后登录时间
        userMapper.updateLastLogin(user.getUserId());

        // 6. 组装返回数据给前端
        Map<String, Object> resultData = new HashMap<>();
        resultData.put("token", token);
        resultData.put("userId", user.getUserId());
        resultData.put("username", user.getUsername());
        resultData.put("avatar", user.getAvatarUrl());

        return resultData;
    }

    @Transactional
    @Override
    public void register(RegisterDTO registerDTO) {
        // 1. 校验用户名是否已存在
        User existUser = userMapper.findByUsername(registerDTO.getUsername());
        if (existUser != null) {
            throw new RuntimeException("用户名已存在");
        }

        // 2. 准备 User 对象
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        // ⚠️ 注意：这里暂时用明文，实际项目请加密：BCrypt.hashpw(password)
        user.setPasswordHash(registerDTO.getPassword());
        user.setEmail(registerDTO.getEmail());

        // 3. 插入用户表 (MyBatis 会自动把生成的 ID 填回 user.userId)
        userMapper.insert(user);

        // 4. 分配默认角色 (假设 ID=5 是普通用户 ROLE_USER)
        // 如果你的数据库里 ROLE_USER 的 ID 不是 5，请修改这里
        userRoleMapper.insert(user.getUserId(), 5L);
    }

    @Override
    @Transactional
    public void updateUserRole(Long currentUserId, ChangeRoleDTO changeRoleDTO) {
        // 1. [权限校验] 查询当前操作者有哪些角色
        List<String> roles = userRoleMapper.findRoleNamesByUserId(currentUserId);

        // 2. 检查是否包含 教师 或 管理员 权限
        boolean hasPermission = roles.contains("ROLE_TEACHER") || roles.contains("ROLE_ADMIN");
        if (!hasPermission) {
            throw new RuntimeException("无权操作：只有教师或管理员可以修改角色");
        }

        // 3. [业务执行] 修改目标用户的角色
        // 策略：先删除旧角色，再添加新角色
        userRoleMapper.deleteByUserId(changeRoleDTO.getTargetUserId());
        userRoleMapper.insert(changeRoleDTO.getTargetUserId(), changeRoleDTO.getNewRoleId());
    }
}