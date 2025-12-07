package com.zafu.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

/**
 * 地点/景点图片详情对象
 * 用于图集展示，包含图片URL和说明
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "景点图片详情对象")
public class LocationImageVO implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "图片URL地址", example = "http://example.com/tiantai_01.jpg")
    private String url;

    @Schema(description = "图片说明/版权信息", example = "摄于2024年春，摄影师：王某")
    private String description;

    // 假设数据库还有 sort 字段来排序
    @Schema(description = "图片排序值")
    private Integer sort;
}