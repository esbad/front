package com.zafu.mapper;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserRoleMapper {

    /**
     * 插入用户和角色的关联记录
     * @param userId 用户ID
     * @param roleId 角色ID
     */
    @Insert("INSERT INTO t_user_role (user_id, role_id) VALUES (#{userId}, #{roleId})")
    void insert(@Param("userId") Long userId, @Param("roleId") Long roleId);

    /**
     * [新增] 根据用户ID查询他拥有的所有角色名称
     * 比如返回: ["ROLE_TEACHER", "ROLE_USER"]
     */
    @Select("SELECT r.role_name FROM t_role r " +
            "LEFT JOIN t_user_role ur ON r.role_id = ur.role_id " +
            "WHERE ur.user_id = #{userId}")
    List<String> findRoleNamesByUserId(Long userId);

    /**
     * [新增] 删除用户的所有角色 (修改角色前先清空旧角色)
     */
    @Delete("DELETE FROM t_user_role WHERE user_id = #{userId}")
    void deleteByUserId(Long userId);
}