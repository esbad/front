package com.zafu.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 用户个人信息详情及编辑视图对象
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "用户个人信息详情")
public class UserDetailVO implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "电子邮箱")
    private String email;

    @Schema(description = "头像URL")
    private String avatarUrl;

    // --- 扩展信息（需要确保数据库有对应字段）---

    @Schema(description = "学术头衔/职位", example = "博士候选人")
    private String academicTitle;

    @Schema(description = "个人简介（长文本）")
    private String bio;

    @Schema(description = "用户角色列表", example = "[\"ROLE_ADMIN\", \"ROLE_TEACHER\"]")
    private List<String> roles; // 从 UserRoleMapper 查询获得
}