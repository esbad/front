package com.zafu.pojo.vo;

import lombok.Data;
import java.util.List;

/**
 * 诗文列表展示对象 (对应 API 文档 /poems 接口的 list 项)
 * 只包含列表页需要的轻量级数据
 */
@Data
public class PoemListVO {
    private Integer id;
    private String title;
    private String authorName;  // 注意：这里是人名，不是ID
    private String dynasty;
    private String preview;     // 诗文摘要（前两句）
    private List<String> tags;  // 标签列表 (如：唐诗, 写景)
    private Integer viewCount;
    private String imageUrl;
    private String specificLocation; // 原文地点描述
    private String adminDistrict;

}