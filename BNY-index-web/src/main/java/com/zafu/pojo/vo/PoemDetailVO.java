package com.zafu.pojo.vo;

import com.zafu.pojo.Poet;
import lombok.Data;
import java.util.List;

/**
 * 诗文详情展示对象 (对应 API 文档 /poems/{id} 接口)
 * 包含所有详细信息
 */
@Data
public class PoemDetailVO {
    private Integer id;
    private String title;
    private String dynasty;
    private String content;

    // 嵌套对象：作者信息
    private Poet author;

    // 辅助信息
    private String notes;
    private String background;
    private String specificLocation; // 原文地点描述
    private String adminDistrict;
    // 预留给后续功能的字段
    // private LocationVO location;
    // private List<ClassicVO> classics;

    private Integer viewCount;
    private Boolean isLiked;      // 当前用户是否点赞
    private Boolean isCollected;  // 当前用户是否收藏
}