package com.zafu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 诗文实体类 - 对应数据库 poem 表
 * </p>
 *
 * @author Zafu-Dev
 * @since 2025-12-03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("poem")
@Schema(description = "诗文库主表")
public class Poem implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    // --- 核心信息 ---

    @Schema(description = "诗文标题", requiredMode = Schema.RequiredMode.REQUIRED, example = "南隐游泉山")
    @TableField("title")
    private String title;

    @Schema(description = "外键：关联poet表的id")
    @TableField("poet_id")
    private Integer poetId;

    @Schema(description = "朝代")
    @TableField("dynasty")
    private String dynasty;

    @Schema(description = "诗文正文内容")
    @TableField("content")
    private String content;

    // --- 辅助展示信息 ---

    @Schema(description = "原书注释")
    @TableField("notes")
    private String notes;

    @Schema(description = "创作背景")
    @TableField("background")
    private String background;

    @Schema(description = "原地点描述")
    @TableField("specific_location")
    private String specificLocation;

    @Schema(description = "行政区划")
    @TableField("admin_district")
    private String adminDistrict;

    @Schema(description = "外键：关联location表的id")
    @TableField("location_id")
    private Integer locationId;

    @Schema(description = "诗文配图/意境图")
    @TableField("image_url")
    private String imageUrl;

    // --- 状态与统计 (你补充的部分) ---

    @Schema(description = "是否考证: 0-未考证, 1-已考证")
    @TableField("is_verified")
    private Integer isVerified;

    @Schema(description = "阅读量/热度")
    @TableField("view_count")
    private Integer viewCount;

    @Schema(description = "点赞数量")
    @TableField("like_count")
    private Integer likeCount;

    @Schema(description = "收藏数量")
    @TableField("collect_count")
    private Integer collectCount;

    // --- 系统时间 ---

    @Schema(description = "创建时间")
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}