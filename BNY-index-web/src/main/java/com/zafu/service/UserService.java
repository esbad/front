package com.zafu.service;

import com.zafu.pojo.dto.ChangeRoleDTO;
import com.zafu.pojo.dto.RegisterDTO;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

public interface UserService {

    /**
     * 用户登录业务逻辑
     * @param username 用户名
     * @param password 密码
     * @return 登录成功后的数据 Map (包含 token, userId 等)
     */
    Map<String, Object> login(String username, String password);

    @Transactional
        // 开启事务
    void register(RegisterDTO registerDTO);

    void updateUserRole(Long currentUserId, ChangeRoleDTO changeRoleDTO);

}