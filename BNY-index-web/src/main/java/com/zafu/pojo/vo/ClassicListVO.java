package com.zafu.pojo.vo;

import lombok.Data;

/**
 * 典籍列表展示对象 (对应 /api/classics 接口)
 */
@Data
public class ClassicListVO {
    private Integer id;
    private String name;           // 书名
    private String poet;
    private String imageUrl;        // 封面图
    private String dynasty;         // 朝代
    private String introduce;     // 简介 (前端只展示前两行)


    // 用于前端展示的标签 (如: 核心馆藏)
    private String type;
}