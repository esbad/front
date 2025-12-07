package com.zafu.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 诗人列表视图对象
 * 对应接口：GET /api/poets
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "诗人列表展示对象")
public class PoetListVO implements Serializable {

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

    @Schema(description = "高光时刻/头衔", example = "诗仙")
    private String highlight;

    @Schema(description = "生平简介 (列表页通常截取前50-100字)", example = "李白（701年－762年），字太白...")
    private String bio;

    @Schema(description = "头像链接")
    private String avatarUrl;

    // --- 后端计算字段 ---

    @Schema(description = "收录诗词总数 (计算字段)", example = "124")
    private Integer poemCount;

    @Schema(description = "姓名首字母 (计算字段)", example = "L")
    private String initial;
}