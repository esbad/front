package com.zafu.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

/**
 * 典籍详情展示对象 (对应 /api/classics/{id} 接口)
 * 包含典籍的详细介绍、版本档案、编者信息等。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "典籍详情展示对象")
public class ClassicDetailVO implements Serializable {
    private static final long serialVersionUID = 1L;

    // --- 基础信息 ---
    @Schema(description = "典籍ID")
    private Integer id;

    @Schema(description = "书名", example = "《全唐诗》")
    private String name;

    @Schema(description = "朝代", example = "清代")
    private String dynasty;

    @Schema(description = "编者/责任人", example = "彭定求 等编")
    private String poet;            // 实际是编者信息

    @Schema(description = "简介/提要 (完整版)", example = "《全唐诗》是清康熙四十四年（1705年），彭定...")
    private String introduce;

    // --- 版本与统计 ---
    @Schema(description = "成书年代", example = "康熙四十四年 (1705)")
    private String time;

    @Schema(description = "册数或卷数", example = "九百卷")
    private String volume;

    @Schema(description = "收录诗人数量", example = "二千二百余人")
    private String poetNumber;

    @Schema(description = "收录诗文数量", example = "四万八千九百余首")
    private String poemNumber;

    @Schema(description = "版本类型", example = "御制诗局本")
    private String version;

    @Schema(description = "收藏机构", example = "故宫博物院")
    private String organ;

    @Schema(description = "字体", example = "宋体 (铜活字)")
    private String font;

    @Schema(description = "状态", example = "未数字化")
    private String status;          // 状态描述

    // --- 资源与统计 ---
    @Schema(description = "书籍封面或画本图片URL")
    private String imageUrl;

    @Schema(description = "书籍下载路径URL")
    private String bookUrl;

    @Schema(description = "浏览数/热度")
    private Integer viewCount;

    @Schema(description = "点赞数")
    private Integer likeCount;

    @Schema(description = "收藏数")
    private Integer collectCount;

    @Schema(description = "考证信息 (0/考证者名)", example = "0")
    private String isVerified;
}