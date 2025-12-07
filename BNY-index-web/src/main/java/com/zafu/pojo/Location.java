package com.zafu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 地点/景点实体类 - 对应数据库 location 表
 * </p>
 *
 * @author Zafu-Dev
 * @since 2025-12-03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("location")
@Schema(description = "地点/景点库主表")
public class Location implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    // --- 基础信息 ---

    @Schema(description = "地点/景点名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "天台山")
    @TableField("name")
    private String name;

    @Schema(description = "行政区划/具体地址")
    @TableField("address")
    private String address;

    @Schema(description = "地点详情")
    @TableField("description")
    private String description;

    @Schema(description = "官方评级", example = "5A")
    @TableField("grade")
    private String grade;

    @Schema(description = "高光时刻/特色")
    @TableField("highlight")
    private String highlight;

    @Schema(description = "历史沿革")
    @TableField("history")
    private String history;

    @Schema(description = "开放时间", example = "08:00-17:00")
    @TableField("time")
    private String time;

    // --- 地理数据 ---

    @Schema(description = "经度", example = "120.123456")
    @TableField("longitude")
    private String longitude; // 对应数据库 decimal(10,6)，使用 BigDecimal 保证精度

    @Schema(description = "纬度", example = "30.654321")
    @TableField("latitude")
    private String latitude;  // 对应数据库 decimal(10,6)

    // [修改点] 将 Integer 改为 String，以兼容 "平均50米" 这种文本数据
    @Schema(description = "海拔(米/描述)")
    @TableField("altitude")
    private String altitude;

    // --- 媒体信息 ---

    @Schema(description = "景点封面大图 URL")
    @TableField("cover_image")
    private String coverImage;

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

    @Schema(description = "创建时间")
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}