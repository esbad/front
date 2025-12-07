package com.zafu.controller;

import com.zafu.pojo.Result;
import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.ClassicDetailVO;
import com.zafu.pojo.vo.ClassicListVO;
import com.zafu.service.ClassicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 典籍模块接口
 */
@RestController
@RequestMapping("/api/classics")
public class ClassicController {

    @Autowired
    private ClassicService classicService;

    /**
     * 1. 典籍列表查询
     * URL: GET /api/classics?category=ancient&sort=hot
     */
    @GetMapping
    public Result<PageResult<ClassicListVO>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "9") int size,
            @RequestParam(required = false) String type, // 分类
            @RequestParam(required = false) String keyword,  // 搜索
            @RequestParam(defaultValue = "hot") String sort  // 排序
    ) {
        PageResult<ClassicListVO> result = classicService.getClassicList(page, size, type, keyword, sort);
        return Result.success(result);
    }

    /**
     * 2. 典籍详情查询
     * URL: GET /api/classics/{id}
     */
    @GetMapping("/{id}")
    public Result<ClassicDetailVO> detail(@PathVariable Integer id) {
        ClassicDetailVO detail = classicService.getClassicDetail(id);
        if (detail == null) {
            return Result.error("典籍不存在");
        }
        System.out.println("后端查询到的数据：" + detail);
        return Result.success(detail);
    }

    /**
     * 3. 获取左侧分类菜单
     * URL: GET /api/classics/categories
     */
    @GetMapping("/categories")
    public Result<List<Map<String, String>>> getCategories() {
        return Result.success(classicService.getCategories());
    }

    /**
     * 4. [TODO] 查询该典籍收录的诗文列表
     * 需要在 PoemMapper 中实现 selectByClassicId 后开放
     * URL: GET /api/classics/{id}/poems
     */
    /*
    @GetMapping("/{id}/poems")
    public Result<PageResult<PoemListVO>> getPoemsByClassic(
            @PathVariable Integer id,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        // PageResult<PoemListVO> result = poemService.getPoemsByClassicId(id, page, size);
        // return Result.success(result);
        return Result.success(null);
    }
    */
}