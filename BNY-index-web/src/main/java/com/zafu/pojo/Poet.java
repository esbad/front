package com.zafu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 诗人实体类 - 对应数据库 poet 表
 * </p>
 *
 * @author Zafu-Dev
 * @since 2025-12-03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("poet")
@Schema(description = "诗人库主表")
public class Poet implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    // --- 基础信息 ---

    @Schema(description = "诗人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "李白")
    @TableField("name")
    private String name;

    @Schema(description = "字")
    @TableField("zi")
    private String zi;

    @Schema(description = "号")
    @TableField("hao")
    private String hao;

    @Schema(description = "朝代", example = "唐代")
    @TableField("dynasty")
    private String dynasty;

    @Schema(description = "出生年份", example = "701")
    @TableField("birth_year")
    private String birthYear;

    @Schema(description = "去世年份", example = "762")
    @TableField("death_year")
    private String deathYear;

    // --- 文学与生平 ---

    @Schema(description = "文学风格")
    @TableField("literary_style")
    private String literaryStyle;

    @Schema(description = "高光时刻/特色")
    @TableField("highlight")
    private String highlight;

    @Schema(description = "生平简介")
    @TableField("bio")
    private String bio;

    @Schema(description = "诗人头像URL路径")
    @TableField("avatar_url")
    private String avatarUrl;

    // --- 状态与统计 ---

    @Schema(description = "是否考证: 0-未考证, 1-已考证")
    @TableField("is_verified")
    private Integer isVerified;

    @Schema(description = "浏览数量")
    @TableField("view_count")
    private Integer viewCount;

    @Schema(description = "点赞数量")
    @TableField("like_count")
    private Integer likeCount;

    @Schema(description = "收藏数量")
    @TableField("collect_count")
    private Integer collectCount;

    // --- 系统时间 ---

    @Schema(description = "记录创建时间")
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @Schema(description = "记录最后更新时间")
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}