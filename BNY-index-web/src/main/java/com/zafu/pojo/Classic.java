package com.zafu.pojo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 典籍实体类 - 对应数据库 book 表
 */
@Data
public class Classic {
    private Integer id;
    private String name;            // 书名 (对应 title)
    private String dynasty;         // 朝代
    private String introduce;       // 提要/简介

    // 统计信息
    private String time;            // 成书年代 (如: 清康熙四十四年)
    private String volume;          // 卷数 (如: 900)
    private Integer poetNumber;     // 收录诗人数
    private Integer poemNumber;     // 收录诗作数

    // 版本档案
    private String poemVersion;     // 版本 (如: 武英殿本)
    private String organ;           // 机构 (如: 扬州诗局)
    private String font;            // 字体 (如: 宋体)
    private Integer status;         // 状态 (1: 已数字化)

    // 资源链接
    private String imageUrl;        // 封面图
    private String bookUrl;         // PDF下载链接

    // 分类字段 (建议新增，用于"古籍善本/地方方志"筛选)
    private String category;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}