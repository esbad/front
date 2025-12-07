package com.zafu.pojo.dto;

import lombok.Data;

@Data
public class PoemUploadDTO {
    // --- 核心必填项 ---
    private String title;           // 对应 poem.title (诗文标题)
    private String authorName;      // 对应 poem.poet_id (前端传名字，后端转ID，不存在则根据权限新建)
    private String dynasty;         // 对应 poem.dynasty (朝代)
    private String content;         // 对应 poem.content (正文)

    // --- 辅助展示信息 (对应提供的 Excel 列) ---
    private String notes;           // 对应 poem.notes (原书注释)
    private String background;      // 对应 poem.background (创作背景)

    // --- 地点相关 ---
    private String specificLocation;// 对应 poem.specific_location (原地点描述)
    private String adminDistrict;   // 对应 poem.admin_district (行政区划)
    private Integer locationId;     // 对应 poem.location_id (关联的景点ID，如果是从地图选点)

    // --- 媒体信息 ---
    private String imageUrl;        // 对应 poem.image_url (配图)
}