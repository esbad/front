package com.zafu.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 诗人详情展示对象 (对应 /api/poets/{id} 接口)
 * 包含所有详细信息，如文学风格、完整生平、生卒年等。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "诗人详情展示对象")
public class PoetDetailVO implements Serializable {
    private static final long serialVersionUID = 1L;

    // --- 基础信息 ---
    @Schema(description = "诗人ID")
    private Integer id;

    @Schema(description = "诗人姓名", example = "李白")
    private String name;

    @Schema(description = "朝代", example = "唐")
    private String dynasty;

    @Schema(description = "字", example = "太白")
    private String zi;

    @Schema(description = "号", example = "青莲居士")
    private String hao;

    @Schema(description = "头像链接")
    private String avatarUrl;

    // --- 核心内容与生卒年 ---

    @Schema(description = "高光时刻/头衔", example = "诗仙")
    private String highlight;

    @Schema(description = "完整的生平简介")
    private String bio;

    @Schema(description = "完整的文学风格")
    private String literaryStyle;

    @Schema(description = "出生年份", example = "701")
    private String birthYear;

    @Schema(description = "去世年份", example = "762")
    private String deathYear;

    // 如果后端直接拼接了，这里保留
    @Schema(description = "生卒年 (拼接字段)", example = "701-762")
    private String birthDeath;

    // --- 统计与状态 ---

    @Schema(description = "浏览数/热度", example = "1024")
    private Integer viewCount;

    @Schema(description = "点赞数", example = "100")
    private Integer likeCount;

    @Schema(description = "收藏数", example = "50")
    private Integer collectCount;

    // 后端计算字段
    @Schema(description = "收录诗文数量", example = "124")
    private Integer poemCount;

    // 考证信息 (is_verified 存考证者ID/名字/状态，这里用 String 承接)
    @Schema(description = "考证信息 (0/考证者名)", example = "王小明")
    private String isVerified;
}