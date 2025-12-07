package com.zafu.controller;

import com.zafu.pojo.Result;
import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.PoetDetailVO;
import com.zafu.pojo.vo.PoetListVO;
import com.zafu.service.PoetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 诗人模块接口
 */
@RestController
@RequestMapping("/api/poets")
public class PoetController {

    @Autowired
    private PoetService poetService;

    /**
     * 1. 诗人列表查询 (支持分页、筛选)
     * URL: GET /api/poets?page=1&size=9&dynasty=盛唐&keyword=李白
     */
    @GetMapping
    public Result<PageResult<PoetListVO>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "9") int size, // UI是3列卡片，建议用 9 或 12
            @RequestParam(required = false) String keyword, // 搜名字
            @RequestParam(required = false) String dynasty, // 搜朝代
            @RequestParam(required = false) String letter   // 搜首字母 (A-Z)
    ) {
        PageResult<PoetListVO> result = poetService.getPoetList(page, size, keyword, dynasty, letter);
        return Result.success(result);
    }

    /**
     * 2. 诗人详情查询
     * URL: GET /api/poets/{id}
     */
    @GetMapping("/{id}")
    public Result<PoetDetailVO> detail(@PathVariable Integer id) {
        PoetDetailVO detail = poetService.getPoetDetail(id);
        if (detail == null) {
            return Result.error("诗人不存在");
        }
        return Result.success(detail);
    }
}