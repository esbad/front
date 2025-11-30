package com.zafu.pojo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 诗人实体类 - 对应数据库 poet 表
 */
@Data
public class Poet {
    private Integer id;
    private String name;        // 姓名
    private String dynasty;     // 朝代
    private String bio;         // 生平简介
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}