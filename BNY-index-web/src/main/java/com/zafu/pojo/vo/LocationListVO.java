package com.zafu.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

/**
 * 风景名胜列表展示对象 (对应 /api/locations 接口的 list 项)
 * 包含列表页所需的轻量级数据
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "风景名胜列表展示对象")
public class LocationListVO implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "景点ID")
    private Integer id;

    @Schema(description = "景点名称", example = "兰亭")
    private String name;

    @Schema(description = "封面图片链接")
    private String coverImage;

    @Schema(description = "拼接地址（市/县）", example = "绍兴桐桥")
    private String address;

    @Schema(description = "景点概况/详细描述")
    private String description;

    // --- 标签信息 ---
    @Schema(description = "官方评级", example = "4A")
    private String grade;

    @Schema(description = "高光时刻/特色", example = "唐诗之路精华地")
    private String highlight;

    @Schema(description = "适宜季节或开放时间", example = "春季、秋季")
    private String time;

    // --- 统计信息 ---
    @Schema(description = "关联诗文数量 (后端计算字段)", example = "120")
    private Integer poemCount;
}