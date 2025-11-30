package com.zafu.mapper;

import com.zafu.pojo.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {

    // 根据用户名查询用户
    @Select("SELECT user_id, username, password_hash, email, avatar_url, created_at, last_login " +
            "FROM t_user WHERE username = #{username}")
    User findByUsername(String username);

    // 更新最后登录时间
    @Update("UPDATE t_user SET last_login = NOW() WHERE user_id = #{userId}")
    void updateLastLogin(Long userId);

    /**
     * [新增] 插入新用户
     * * 1. useGeneratedKeys = true: 告诉 MyBatis 使用数据库自增的主键
     * 2. keyProperty = "userId": 告诉 MyBatis 把生成的主键值，填入 User 对象的 userId 属性中
     */
    @Insert("INSERT INTO t_user (username, password_hash, email, created_at) " +
            "VALUES (#{username}, #{passwordHash}, #{email}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "userId")
    void insert(User user);
}