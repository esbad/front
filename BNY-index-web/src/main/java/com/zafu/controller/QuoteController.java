package com.zafu.controller;

import com.zafu.pojo.Result;
import com.zafu.utils.PageResult;
import com.zafu.pojo.vo.QuoteListVO;
import com.zafu.service.QuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 名句模块接口
 */
@RestController
@RequestMapping("/api/quotes")
public class QuoteController {

    @Autowired
    private QuoteService quoteService;

    /**
     * 1. 名句列表查询 (支持搜索、作者、季节筛选)
     * URL: GET /api/quotes?keyword=明月&season=秋
     */
    @GetMapping
    public Result<PageResult<QuoteListVO>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String season,
            @RequestParam(required = false) String sentiment
    ) {
        PageResult<QuoteListVO> result = quoteService.getQuoteList(page, size, keyword, author, season,sentiment);
        return Result.success(result);
    }
}