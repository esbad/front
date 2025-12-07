package com.zafu.pojo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 名句实体类 - 对应数据库 quote 表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "名句实体类")
public class Quote implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private Integer id;

    @Schema(description = "名句内容", example = "床前明月光")
    private String content;

    @Schema(description = "关联的诗文ID")
    private Integer poemId;

    // --- 赏析与翻译 ---
    @Schema(description = "名句赏析")
    private String sentiment;

    @Schema(description = "现代文翻译")
    private String imagery;

    // --- 冗余字段 (方便快速查询) ---
    @Schema(description = "作者", example = "李白")
    private String author;

    @Schema(description = "朝代", example = "唐代")
    private String dynasty;

    @Schema(description = "季节", example = "秋")
    private String season;

    // --- 统计与状态 ---
    @Schema(description = "热度/点击量")
    private Integer viewCount;

    @Schema(description = "点赞数")
    private Integer likeCount;

    @Schema(description = "收藏数")
    private Integer collectCount;

    @Schema(description = "是否考证 (0-未考证, 1-已考证)")
    private Integer isVerified;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;
}