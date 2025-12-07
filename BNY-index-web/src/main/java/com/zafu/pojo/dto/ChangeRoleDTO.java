package com.zafu.pojo.dto;

import lombok.Data;

@Data
public class ChangeRoleDTO {
    private Long targetUserId; // 要修改的目标用户ID
    private Long newRoleId;    // 新的角色ID
}