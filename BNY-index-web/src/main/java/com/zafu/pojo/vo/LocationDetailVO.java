package com.zafu.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 风景名胜详情展示对象 (对应 /api/locations/{id} 接口)
 * 包含所有详细信息，如历史文脉、地理坐标及关联诗文。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "风景名胜详情展示对象")
public class LocationDetailVO implements Serializable {
    private static final long serialVersionUID = 1L;

    // --- 基础信息 ---
    @Schema(description = "景点ID")
    private Integer id;

    @Schema(description = "景点名称", example = "天姥山")
    private String name;

    @Schema(description = "特色/副标题", example = "唐诗之路精华地")
    private String highlight;

    @Schema(description = "官方评级", example = "4A")
    private String grade;

    @Schema(description = "封面图片链接")
    private String coverImage;

    @Schema(description = "拼接地址（市/县）", example = "绍兴 · 新昌")
    private String address;

    // --- 统计数据 ---
    @Schema(description = "浏览数量")
    private Integer viewCount;

    @Schema(description = "点赞数量")
    private Integer likeCount;

    @Schema(description = "收藏数量")
    private Integer collectCount;

    // --- 核心文本 ---
    @Schema(description = "景点概况/详细描述")
    private String description;

    @Schema(description = "历史文脉/沿革")
    private String history;

    // --- 地理档案 ---
    @Schema(description = "海拔(米)")
    private String altitude;

    @Schema(description = "适宜季节或开放时间", example = "春季、秋季")
    private String time;

    // --- 地图坐标 ---
    @Schema(description = "经度/坐标串")
    private String longitude;

    // --- 关联数据 ---
    @Schema(description = "关联的前3首热门诗文列表")
    private List<PoemListVO> topPoems;

    // --- 【更新图集字段】 ---
    @Schema(description = "景点图片集（包含URL和说明的列表）")
    private List<LocationImageVO> imageGallery; // 👈 替换为嵌套 VO
}