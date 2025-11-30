package com.zafu.pojo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 诗文实体类 - 对应数据库 poem 表
 */
@Data
public class Poem {
    private Integer id;
    private String title;           // 标题
    private Integer poetId;         // 作者ID (外键)
    private String dynasty;         // 朝代
    private String content;         // 正文内容

    // 辅助展示信息
    private String notes;           // 注释
    private String background;      // 背景
    private String specificLocation;// 具体地点描述(文本)
    private String adminDistrict;   // 行政区划(文本)
    private String imageUrl;        // 配图URL

    // 关联外键 (预留)
    private Integer locationId;     // 地点ID

    // 数据统计与管理
    private Integer viewCount;      // 阅读量
    private LocalDateTime createdAt;// 创建时间
    private LocalDateTime updatedAt;// 更新时间
}