package com.zafu.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 名句列表展示对象 (对应 /api/quotes 接口)
 * 用于列表页展示的精简信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "名句列表展示对象")
public class QuoteListVO implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "名句ID")
    private Integer id;

    @Schema(description = "名句内容", example = "举头望明月，低头思故乡。")
    private String quote;

    @Schema(description = "作者", example = "李白")
    private String author;

    @Schema(description = "朝代", example = "唐代")
    private String dynasty;

    @Schema(description = "出处诗名 (来源标题)", example = "静夜思")
    private String sourceTitle;

    @Schema(description = "点赞数 (热度展示)", example = "1024")
    private Integer likeCount;

    @Schema(description = "关联诗文ID (用于跳转原文)", example = "1001")
    private Integer poemId;

}